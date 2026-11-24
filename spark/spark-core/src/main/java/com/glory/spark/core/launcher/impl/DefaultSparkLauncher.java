/*
 * Copyright (c) 2025. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.spark.core.launcher.impl;


import com.glory.foundation.basic.domain.AbstractExecutorAdapter;
import com.glory.foundation.client.mocker.MockObserver;
import com.glory.spark.core.component.provider.SparkTypeGenerator;
import com.glory.spark.core.context.SparkContext;
import com.glory.spark.core.delegate.controller.ControllerDelegate;
import com.glory.spark.core.delegate.filter.TypeFilterDelegate;
import com.glory.spark.core.delegate.provider.ProviderDelegate;
import com.glory.spark.core.domain.SparkCodeSpec;
import com.glory.spark.core.domain.SparkResult;
import com.glory.spark.core.domain.type.ConditionMode;
import com.glory.spark.core.exception.ExceptionManager;
import com.glory.spark.core.exception.SparkException;
import com.glory.spark.core.launcher.SparkLauncher;
import com.glory.spark.core.snapshot.listener.SnapshotListener;
import jakarta.annotation.Nonnull;
import org.jspecify.annotations.NonNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.Assert;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.util.List;

/**
 * @author : YY
 * @date : 2025/10/29
 * @descprition :
 *
 */

public class DefaultSparkLauncher extends AbstractExecutorAdapter implements SparkLauncher {

    private final Logger logger = LoggerFactory.getLogger(getClass());
    private ProviderDelegate providerDelegate;
    private ControllerDelegate controllerDelegate;
    private SnapshotListener snapshotListener;
    private ExceptionManager exceptionManager;
    private TypeFilterDelegate typeFilterDelegate;
	private SparkTypeGenerator typeGenerator;
    @Override
	@MockObserver(condition = "spark.launcher.mocker.enabled")//if true,mock the spark function
    public <E, T> SparkResult<E> transmit(@Nonnull SparkContext<T> context) {
        Assert.hasLength(context.getSparkCode(),"sparkCode is empty.");
        SparkResult<E> result = SparkResult.Success(context);
        try{
            List<SparkCodeSpec> codeSpecs = loadSparkCodesWithType(context); //providerDelegate.provide(context);//find spark type controller by sparkCode
            if (CollectionUtils.isEmpty(codeSpecs)){//return if can't find sparkType
                logger.info("Spark[{}] provide codeSpecs is empty.",context.getSparkCode());
                result.addMessage("Spark[%s] load sparkCodes are empty.".formatted(context.getSparkCode()));
                return result;
            }
            logger.debug("Spark[{}] provide codeSpecs size:{}.",context.getSparkCode(),codeSpecs.size());
            context.setListener(snapshotListener);
            for(SparkCodeSpec codeSpec: codeSpecs){//foreach all sparkCodes
                try{
                    doProcess(context, codeSpec, result);
                }catch (Exception e){
                    logger.warn("Spark[{}] transmit exception :",context.getSparkCode(),e);
                    context.getListener().updateCode(codeSpec,e);
                    exceptionManager.handle(new SparkException(e).setContext(context));//handle exception
                }finally {
                    context.getListener().updateCode(codeSpec,null);
                }
            }
        }catch (Exception e){
            logger.warn("Spark[{}] transmit exception :",context.getSparkCode(),e);
            exceptionManager.handle(new SparkException(e).setContext(context));//handle exception
        }
        return result;
    }

    private <E, T> void doProcess(@NonNull SparkContext<T> context, SparkCodeSpec codeSpec, SparkResult<E> result) {
        SparkContext<T> codeContext = codeSpec.copy();
        snapshotListener.capture(codeContext);//log snapshot
        if (typeFilterDelegate.filter(codeContext)){//filter effective and enabled codeSpec
            if (codeSpec.isSync()){// sync process
                SparkResult<E> sr =controllerDelegate.process(codeContext);
                result.updateResult(sr);
            }else {//async process,ignored result
                controllerDelegate.asyncProcess(codeContext);
            }
        }else {
            logger.debug("Spark[{}] codeSpec[{}] excluded with filter.", context.getSparkCode(), codeSpec.getType());
        }
    }

    private <T>List<SparkCodeSpec> loadSparkCodesWithType(SparkContext<T> context){
		if (StringUtils.hasLength(context.getTaskCode())){
			context.addConditionMode(ConditionMode.TaskCode);
		}
		if (!StringUtils.hasLength(context.getType())){
			return providerDelegate.provide(context);
		}
		context.addConditionMode(ConditionMode.Type);
		return typeGenerator.generate(context);
	}

    @Autowired
    public void setSnapshotListener(SnapshotListener snapshotListener) {
        this.snapshotListener = snapshotListener;
    }

    @Autowired
    public void setProviderDelegate(ProviderDelegate providerDelegate) {
        this.providerDelegate = providerDelegate;
    }

    @Autowired
    public void setControllerDelegate(ControllerDelegate controllerDelegate) {
        this.controllerDelegate = controllerDelegate;
    }

    @Autowired
    public void setExceptionManager(ExceptionManager exceptionManager) {
        this.exceptionManager = exceptionManager;
    }

    @Autowired
    public void setTypeFilterDelegate(TypeFilterDelegate typeFilterDelegate) {
        this.typeFilterDelegate = typeFilterDelegate;
    }

	@Autowired
	public void setTypeGenerator(SparkTypeGenerator typeGenerator) {
		this.typeGenerator = typeGenerator;
	}
}
