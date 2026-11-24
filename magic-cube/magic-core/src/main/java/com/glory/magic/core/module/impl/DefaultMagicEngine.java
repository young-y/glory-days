/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.magic.core.module.impl;

import com.glory.foundation.basic.domain.AbstractExecutorAdapter;
import com.glory.foundation.basic.domain.ResultStatus;
import com.glory.foundation.basic.formater.FormatHelper;
import com.glory.magic.domain.exception.MagicException;
import com.glory.magic.core.helper.MagicExplorer;
import com.glory.magic.core.helper.MagicHelper;
import com.glory.magic.core.module.component.engine.MagicEngine;
import com.glory.magic.core.module.delegate.exception.ExceptionHandlerDelegate;
import com.glory.magic.core.module.delegate.handler.MagicHandlerDelegate;
import com.glory.magic.core.module.delegate.processor.MagicProcessorDelegate;
import com.glory.magic.domain.service.MagicResourceService;
import com.glory.magic.domain.snapshot.MagicSnapshotBo;
import com.glory.magic.domain.type.MagicStatus;
import com.glory.magic.core.domain.context.MagicContext;
import com.glory.magic.core.domain.magic.MagicRequest;
import com.glory.magic.core.domain.magic.MagicResponse;
import com.glory.magic.domain.node.MagicNode;
import com.glory.magic.core.domain.node.ResultKeyNameStrategy;
import com.glory.magic.domain.plan.MagicPlanBo;
import com.glory.magic.domain.plan.MagicPlanRuleBo;
import com.glory.magic.domain.service.MagicSnapshotListener;
import jakarta.annotation.Nonnull;
import jakarta.annotation.Resource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.Assert;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

/**
 * @author YY
 * @date 2026/9/15
 * @description: TODO
 */
public class DefaultMagicEngine extends AbstractExecutorAdapter implements MagicEngine {
    private final Logger logger = LoggerFactory.getLogger(DefaultMagicEngine.class);
    private MagicResourceService resourceService;
    private MagicProcessorDelegate magicProcessorDelegate;
    private ExceptionHandlerDelegate exceptionHandlerDelegate;
    private MagicHandlerDelegate magicHandlerDelegate;
    private MagicSnapshotListener snapshotListener;
    @SuppressWarnings("rawtypes")
    @Autowired
    private Map<String, ResultKeyNameStrategy> keyNameStrategyMap;

    @Override
    public <T,R> MagicResponse<R> execute(@Nonnull MagicRequest<T> request) {
        Assert.notNull(request.getData(), "Request data is null.");
        MagicPlanBo plan = request.getPlan();
        if (null == plan){//use request plan if it's plan not null
            String planCode = request.getPlanCode();
            Assert.hasLength(planCode, "PlanCode is empty.");
            plan = resourceService.findPlan(planCode);
            Assert.notNull(plan, String.format("Plan [%s] is not found.", planCode));
        }
        MagicContext context = createContext(request,plan);
        MagicResponse<R> response = new MagicResponse<>();
        response.setTenant(request.getTenant());
        response.setPlanCode(plan.getPlanCode());
        //normal rule
        Consumer<MagicNode> consumer = node -> {
            logger.trace(">> execute node: {}", node.getPath());
            doProcess(context.copyNode(node),response);
        };
        MagicNode rootNode = MagicHelper.traverse(request.getData(), consumer);
        //dynamic rule
        BiConsumer<MagicNode, MagicPlanRuleBo> dynamicConsumer = (node, rule)
                -> doProcess(context.copyDynamicRule(rule,node),response);
        plan.processDynamicRules(rootNode, dynamicConsumer);
        context.setNode(rootNode);
        doHandle(context,response);
        response.setResultMapData(context.getResult().transToMap(getKeyNameStrategy(request,plan)));//result to map
        captureSnapshot(request,response);
        return response;
    }

    private MagicContext createContext(MagicRequest<?> request, MagicPlanBo plan){
        MagicContext context = new MagicContext();
        context.setPlan(plan);
        context.setPlanCode(request.getPlanCode());
        context.setProperties(request.getProperties());
        context.setTenant(request.getTenant());
        context.setDefaultRule(request.getDefaultRule());
        Optional.ofNullable(request.getExceptionStrategy()).ifPresent(context::setExceptionStrategy);
        return context;
    }


    @SuppressWarnings("unchecked")
    private ResultKeyNameStrategy<String> getKeyNameStrategy(MagicRequest<?> request, MagicPlanBo planBo){
        String keyNameStrategy = request.getKeyNameStrategy();//request strategy first
        if (null == keyNameStrategy && null != planBo.getKeyNameStrategy()){//planBo strategy second
            keyNameStrategy = planBo.getKeyNameStrategy();
        }
        ResultKeyNameStrategy<String> nameStrategy =null;
        if (null != keyNameStrategy){// special strategy
            nameStrategy=keyNameStrategyMap.get(keyNameStrategy);
        }
        return null==nameStrategy? ResultKeyNameStrategy.normalCase:nameStrategy;
    }

    private <R> void doHandle(@Nonnull MagicContext context,MagicResponse<R> response){
        try {
            magicHandlerDelegate.handle(context);
        } catch (Exception e) {
            response.addMessage(e.getMessage());
            exceptionHandlerDelegate.handler(new MagicException(e).setStrategy(context.getExceptionStrategy()));
        }
    }

    private <R> void doProcess(@Nonnull MagicContext context,MagicResponse<R> response){
        try {
            magicProcessorDelegate.process(context);
        } catch (Exception e) {
            response.addMessage(e.getMessage());
            exceptionHandlerDelegate.handler(new MagicException(e).setStrategy(context.getExceptionStrategy()));
        }
    }

    private<T,R> void captureSnapshot(MagicRequest<T> req, MagicResponse<R> res){
        MagicSnapshotBo snapshot = new MagicSnapshotBo();
        snapshot.setPlanId(req.getPlan().getListId());
        snapshot.setPlanCode(req.getPlan().getPlanCode());
        snapshot.setRequestContent(FormatHelper.toJson(req));
        snapshot.setResultContent(FormatHelper.toJson(res.getResultMapData()));
        snapshot.setTransmitTime(LocalDateTime.now());
        if (Objects.equals(res.getStatus(), ResultStatus.Success.getValue())){
            snapshot.setStatus(MagicStatus.Success);
        }else {
            snapshot.setStatus(MagicStatus.Failed);
        }
        Optional.ofNullable(res.getMessages())
                .ifPresent(ms->snapshot.setMessage(String.join(",", ms)));
        Optional.ofNullable(req.getSnapshot()).ifPresent(s->snapshot.setRelatedId(s.getListId()));
        snapshotListener.capture(snapshot);
    }

    @Resource
    public void setResourceService(MagicResourceService resourceService) {
        this.resourceService = resourceService;
    }

    @Resource
    public void setMagicProcessorDelegate(MagicProcessorDelegate magicProcessorDelegate) {
        this.magicProcessorDelegate = magicProcessorDelegate;
    }

    @Resource
    public void setExceptionHandlerDelegate(ExceptionHandlerDelegate exceptionHandlerDelegate) {
        this.exceptionHandlerDelegate = exceptionHandlerDelegate;
    }

    @Resource
    public void setMagicHandlerDelegate(MagicHandlerDelegate magicHandlerDelegate) {
        this.magicHandlerDelegate = magicHandlerDelegate;
    }

    @Autowired
    public void setSnapshotListener(MagicSnapshotListener snapshotListener) {
        this.snapshotListener = snapshotListener;
    }
}
