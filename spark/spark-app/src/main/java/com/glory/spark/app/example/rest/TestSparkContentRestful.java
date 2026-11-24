/*
 * Copyright (c) 2025. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.spark.app.example.rest;


import com.glory.spark.content.domain.bo.*;
import com.glory.spark.content.service.local.SparkContentLocalService;
import com.glory.spark.domain.content.bo.SparkContentBo;
import com.glory.spark.domain.content.bo.SparkContentTrackBo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author : YY
 * @date : 2025/12/8
 * @descprition :
 *	模拟远程服务端
 */
@RestController
@RequestMapping("/test/content")
public class TestSparkContentRestful {
	private SparkContentLocalService service;

	@PostMapping("/save")
	@Transactional
	public SparkContentBo saveAndUpdate(@RequestBody SparkContentBo contentBo) {
		return service.saveAndUpdate(contentBo);
	}

	@GetMapping("/find/{listId}")
	public SparkContentBo findById(@PathVariable("listId") Long listId) {
		return service.findById(listId);
	}

	@GetMapping("/findByCode/{sparkCode}")
	public List<SparkContentBo> findBySparkCode(@PathVariable("sparkCode") String sparkCode) {
		return service.findBySparkCode(sparkCode);
	}

	@GetMapping("/findByTask/{taskCode}")
	public List<SparkContentBo> findByTaskCode(@PathVariable("taskCode") String taskCode) {
		return service.findByTaskCode(taskCode);
	}

	@PostMapping("/query")
	public SparkContentResponse<SparkContentBo> queryContents(@RequestBody SparkContentRequest request) {
		return service.queryContents(request);
	}

	@PostMapping("/track/save")
	@Transactional
	public SparkContentTrackBo saveAndUpdate(@RequestBody SparkContentTrackBo trackBo) {
		return service.saveAndUpdate(trackBo);
	}

	@GetMapping("/track/find/{trackId}")
	public SparkContentTrackBo findByTrackId(@PathVariable("trackId") Long trackId) {
		return service.findByTrackId(trackId);
	}

	@GetMapping("/track/findByContent/{contentId}")
	public List<SparkContentTrackBo> findByContentId(@PathVariable("contentId") Long contentId) {
		return service.findByContentId(contentId);
	}

	@PostMapping("/track/query")
	public SparkContentResponse<SparkContentTrackBo> queryTracks(@RequestBody SparkContentRequest request) {
		return service.queryTracks(request);
	}

	@Autowired
	public void setService(SparkContentLocalService service) {
		this.service = service;
	}
}
