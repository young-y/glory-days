/*
 * Copyright (c) 2025. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.spark.app.example.service.impl;


import com.glory.spark.app.example.domain.SparkRequest;
import com.glory.spark.app.example.domain.SparkResponse;
import com.glory.spark.app.example.service.TestSparkService;
import com.glory.spark.core.annotation.Spark;
import com.glory.spark.core.context.SparkContext;
import com.glory.spark.core.domain.SparkResult;
import com.glory.spark.core.launcher.SparkLauncher;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 * @author : YY
 * @date : 2025/11/27
 * @descprition :
 *
 */
@Component
public class TestSparkServiceImpl implements TestSparkService {
	private Logger logger = LoggerFactory.getLogger(getClass());
	@Autowired
	private SparkLauncher launcher;


	@Override
	public SparkResponse<?> process(SparkRequest request) {
		SparkContext<Object> context = new SparkContext<>();
		context.setSparkCode(request.getCode());
		Optional.ofNullable(request.getType()).ifPresent(context::setType);
		Optional.ofNullable(request.getTask()).ifPresent(context::setTaskCode);
		context.setContext(request.getData());
		context.setCodeCallback(spec-> logger.info(">>Code callback:{}",spec.getSparkCode()));
		context.setTaskCallback(spec-> logger.info(">>Task callback:{}",spec.getTaskCode()));
		SparkResponse response = new SparkResponse();
		if (request.isSync()){
			SparkResult<?> transmit = launcher.transmit(context);
			response.setElements(transmit.getElements());
		}else {
			logger.info("async transmit");
			launcher.asyncTransmit(context);
		}
		return response;
	}

	@Override
	@Spark(sparkCode = "sparkTest2")
	public SparkResponse<?> processAnnotation(SparkRequest request) {
		return SparkResponse.Success();
	}
}
