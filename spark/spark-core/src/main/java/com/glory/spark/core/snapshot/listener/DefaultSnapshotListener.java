/*
 * Copyright (c) 2025. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.spark.core.snapshot.listener;


import com.glory.foundation.basic.context.ScopedContext;
import com.glory.foundation.basic.formater.FormatHelper;
import com.glory.spark.core.context.SparkContext;
import com.glory.spark.core.domain.SparkCodeSpec;
import com.glory.spark.core.domain.SparkTaskSpec;
import com.glory.spark.core.domain.type.SourceFrom;
import com.glory.spark.core.domain.type.TaskStatus;
import com.glory.spark.core.helper.SparkHelper;
import com.glory.spark.core.snapshot.domain.bo.SnapshotBo;
import com.glory.spark.core.snapshot.domain.bo.SnapshotDetailBo;
import com.glory.spark.core.snapshot.service.route.SnapshotRouteService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;

import java.time.LocalDateTime;
import java.util.Optional;

/**
 * @author : YY
 * @date : 2025/11/4
 * @descprition :
 *
 */

public class DefaultSnapshotListener implements SnapshotListener {
    private final Logger logger = LoggerFactory.getLogger(getClass());
    private SparkHelper helper;
	private SnapshotRouteService service;
    @Value("${spark.snapshot.enabled:true}")
    private boolean snapshot;
    @Override
    public <T> void capture(SparkContext<T> context) {
        if (snapshot){
            SourceFrom source = context.getSource();
            if (SourceFrom.Compensate != source){
                SnapshotBo info = new SnapshotBo();
                Optional.ofNullable(context.getContext()).ifPresent(obj->{
                    info.setContext(FormatHelper.toJson(obj));
                    info.setContextType(getObjectClassName(obj));
                });
                info.setSparkCode(context.getSparkCode());
                info.setProcessDate(context.getProcessDate());
                Optional.ofNullable(context.getRefObj()).ifPresent(obj->{
                    info.setRefObject(FormatHelper.toJson(obj));
                    info.setRefType(getObjectClassName(obj));
                });
                info.setConditionMode(context.getConditionMode());
                Optional.ofNullable(context.getSerialId()).ifPresent(info::setSerialId);
                info.setAppName(helper.appName());
                info.setContextPath(helper.getContextPath());
                info.setTenant(ScopedContext.getTenantCode());
                info.setDynamicFields(context.getProperties());
                info.setSource(source);
                info.setSaveDetails(false);
                SnapshotBo bo = service.saveAndUpdate(info);
                context.getSparkCodeSpec().setSnapshot( bo);
            }
        }else {
            logger.debug(">>snapshot capture disabled.");
        }
    }

    private String getObjectClassName(Object obj){
        if (null != obj){
            return obj.getClass().getName();
        }
        return null;
    }

    @Override
    public <T> void captureTask(SparkContext<T> context) {
        if (snapshot){
            SnapshotBo bo = context.getSparkCodeSpec().getSnapshot();
            SourceFrom source = context.getSource();
            SparkTaskSpec taskDesc = context.getTaskSpec();
            if (SourceFrom.Compensate == source){// compensate process
                SnapshotDetailBo detail = bo.findDetail(taskDesc.getType(), taskDesc.getTaskCode());
                SnapshotDetailBo newDetail = createSnapshotDetail(bo, taskDesc);
                newDetail.setLastRetryTime(LocalDateTime.now());
                newDetail.setRelatedId(detail.getDetailId());
                newDetail.setSource(source);
                newDetail.setStrategy(context.getRetryStrategy());
                newDetail.setRetryIndex(detail.getRetryIndex()+1);
                taskDesc.setDetail(newDetail);
                bo.addDetail(newDetail);
                detail.setStatus(TaskStatus.Compensate);
                service.saveAndUpdate(detail);
            }else {//normal process
                Optional.ofNullable(bo).ifPresent(o->{
                    SnapshotDetailBo detail = createSnapshotDetail(bo, taskDesc);
                    o.addDetail(detail);
                });
            }
        }else {
            logger.debug(">>snapshot captureTask disabled.");
        }
    }

    private  SnapshotDetailBo createSnapshotDetail(SnapshotBo bo, SparkTaskSpec taskDesc) {
        SnapshotDetailBo detail = new SnapshotDetailBo();
		detail.setSnapshotId(bo.getSnapshotId());
        detail.setSource(bo.getSource());
        detail.setSparkCode(taskDesc.getSparkCode());
        detail.setTaskCode(taskDesc.getTaskCode());
        detail.setDynamicFields(taskDesc.getProperties());
        detail.setType(taskDesc.getType());
        detail.setStatus(TaskStatus.Init);
		detail.setTraceId(ScopedContext.getTraceId());
		detail.setTenant(ScopedContext.getTenantCode());
		taskDesc.setDetail(detail);
        return detail;
    }

//	@Override
//	public <T> void update(SparkContext<T> context) {
//        if (snapshot){
//            Optional.ofNullable(context.getSnapshot()).ifPresent(bo->{
//                Assert.isTrue(bo.getStatus() != TaskStatus.Init,String.format("Spark[%s] status is Init.",bo.getSparkCode()));
//                bo.setSaveDetails(false);//due to async, ignore save detail
//                SnapshotBo ns =service.saveAndUpdate(bo);
//                BeanUtils.copyProperties(ns,bo,bo.getIgnorePropertiesInSync().toArray(String[]::new));
//                logger.debug(">>update snapshot id :{}",bo.getSnapshotId());
//            });
//        }else {
//            logger.debug(">>snapshot update disabled.");
//        }
//	}

    @Override
    public <T> void updateCode(SparkCodeSpec codeSpec,Exception e) {
        Optional.ofNullable(codeSpec.getSnapshot()).ifPresent(bo->{
            bo.setStatus(TaskStatus.Success);
            Optional.ofNullable(e).ifPresent(ex->{
                bo.setStatus(TaskStatus.Fail);
                bo.setMessage(ex.getMessage());
            });
            bo.setSaveDetails(false);//due to async, ignore save detail
            SnapshotBo ns =service.saveAndUpdate(bo);
            BeanUtils.copyProperties(ns,bo,bo.getIgnorePropertiesInSync().toArray(String[]::new));
            Optional.ofNullable(codeSpec.getContext().getCodeCallback()).ifPresent(c->c.callback(codeSpec));
            logger.debug(">>update code snapshot id :{}",bo.getSnapshotId());
        });
    }

    @Override
    public void updateTask(SparkTaskSpec taskDesc,Exception e) {
        if (snapshot) {
            Optional.ofNullable(taskDesc.getDetail()).ifPresent(t->{
                t.setStatus(TaskStatus.Success);
                Optional.ofNullable(e).ifPresent(ex->{
                    if (t.getStatus() != TaskStatus.Compensate){
                        t.setStatus(TaskStatus.Fail);
                        t.setMessage(ex.getMessage());
                    }
                });
                SnapshotDetailBo nbo=service.saveAndUpdate(t);
                BeanUtils.copyProperties(nbo,t.getIgnorePropertiesInSync().toArray(String[]::new));
                logger.debug(">>update task detail id :{}",t.getDetailId());
                Optional.ofNullable(taskDesc.getContext().getTaskCallback()).ifPresent(c->c.callback(taskDesc));
            });

        }else {
            logger.debug(">>snapshot updateTask disabled.");
        }
    }

    @Autowired
    public void setHelper(SparkHelper helper) {
        this.helper = helper;
    }

	@Autowired
	public void setService(SnapshotRouteService service) {
		this.service = service;
	}
}
