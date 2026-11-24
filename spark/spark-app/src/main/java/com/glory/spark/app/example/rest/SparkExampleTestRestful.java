/*
 * Copyright (c) 2025. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.spark.app.example.rest;

import com.glory.spark.app.example.domain.SparkRequest;
import com.glory.spark.app.example.domain.SparkResponse;
import com.glory.spark.app.example.service.TestSparkService;
import com.glory.spark.domain.core.bo.SparkCodeBo;
import com.glory.spark.core.helper.SparkExplorer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author : YY
 * @date : 2025/11/27
 * @descprition :
 *
 */
@RestController
@RequestMapping("/example")
public class SparkExampleTestRestful {

	@Autowired
	private TestSparkService service;
	@Autowired
	private SparkExplorer sparkExplorer;
	@PostMapping("/process")
	public SparkResponse process(@RequestBody SparkRequest request){
		return service.process(request);
	}

	@PostMapping("/transmit")
	public SparkResponse transmit(@RequestBody SparkRequest request){
		return service.processAnnotation(request);
	}
	@GetMapping("/explorer/{type}")
	public List<SparkCodeBo> findSparkCodes(@PathVariable("type") String type){
		return sparkExplorer.findSparkCodeByType(type);
	}
}
