/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.spark.resource.rest;


import com.glory.foundation.basic.formater.FormatHelper;
import com.glory.spark.domain.core.bo.SparkCodeBo;
import com.glory.spark.domain.core.bo.SparkTypeBo;
import com.glory.spark.domain.core.bo.TaskCodeBo;
import com.glory.spark.resource.domain.bo.ResourceRequest;
import com.glory.spark.resource.domain.bo.ResourceResponse;
import com.glory.spark.resource.service.route.ResourcesRouteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Optional;

/**
 * @author : YY
 * @date : 2026/1/12
 * @descprition :
 *
 */
@RestController
@RequestMapping("/resource")
public class ResourcesRestful {

	private ResourcesRouteService service;

	@PostMapping("/code/save")
	@Transactional
	public SparkCodeBo saveSparkCode(@RequestBody SparkCodeBo sparkCodeBo) {
		return service.saveSparkCode(sparkCodeBo);
	}

	@PostMapping("/code/delete/{listId}/{physics}")
	@Transactional
	public ResourceResponse<SparkCodeBo> deleteSparkCode(@PathVariable("listId") Long listId, @PathVariable("physics") boolean physics) {
		 return service.deleteSparkCode(listId,physics);
	}

	@GetMapping("/code/find/{listId}")
	public SparkCodeBo findSparkCode(@PathVariable("listId") Long listId) {
		return service.findSparkCode(listId);
	}

	@GetMapping("/code/findByType/{typeId}")
	public List<SparkCodeBo> findSparkCodes(@PathVariable("typeId") Long typeId) {
		return service.findSparkCodesByType(typeId);
	}

	@GetMapping("/code/findByCode/{code}")
	public List<SparkCodeBo> findSparkCodes(@PathVariable("code") String code) {
		return service.findSparkCodesByCode(code);
	}
	@GetMapping("/code/findCode/{code}/{type}")
	public SparkCodeBo findSparkCode(@PathVariable("code") String code, @PathVariable("type") String type) {
		return service.findSparkCode(code, type);
	}
	@PostMapping("/code/query")
	public ResourceResponse<SparkCodeBo> querySparkCodes(@RequestBody ResourceRequest request) {
		return service.querySparkCodes(request);
	}

	@PostMapping("/type/save")
	@Transactional
	public SparkTypeBo saveSparkType(@RequestBody SparkTypeBo sparkTypeBo) {
		return service.saveSparkType(sparkTypeBo);
	}

	@PostMapping("/type/delete/{listId}/{physics}")
	@Transactional
	public ResourceResponse<SparkTypeBo> deleteSparkType(@PathVariable("listId") Long listId, @PathVariable("physics") boolean physics) {
		 return service.deleteSparkType(listId, physics);
	}

	@GetMapping("/type/find/{listId}")
	public SparkTypeBo findSparkType(@PathVariable("listId") Long listId) {
		return service.findSparkType(listId);
	}

	@GetMapping("/type/findByType/{type}")
	public SparkTypeBo findSparkType(@PathVariable("type") String type) {
		return service.findSparkType(type);
	}

	@PostMapping("/type/query")
	public ResourceResponse<SparkTypeBo> querySparkTypes(@RequestBody ResourceRequest request) {
		return service.querySparkTypes(request);
	}

	@PostMapping("/task/save")
	@Transactional
	public TaskCodeBo saveTaskCode(@RequestBody TaskCodeBo taskCodeBo) {
		return service.saveTaskCode(taskCodeBo);
	}

	@PostMapping("/task/delete/{listId}/{physics}")
	@Transactional
	public ResourceResponse<TaskCodeBo> deleteTaskCode(@PathVariable("listId") Long listId, @PathVariable("physics") boolean physics) {
		 return service.deleteTaskCode(listId,physics);
	}

	@GetMapping("/task/find/{listId}")
	public TaskCodeBo findTaskCode(@PathVariable("listId") Long listId) {
		return service.findTaskCode(listId);
	}

	@GetMapping("/task/findByCode/{codeId}")
	public List<TaskCodeBo> findTaskCodeByCode(@PathVariable("codeId") Long codeId) {
		return service.findTaskCodeByCode(codeId);
	}

	@GetMapping("/task/findByType/{typeId}")
	public List<TaskCodeBo> findTaskCodeByType(@PathVariable("typeId") Long typeId) {
		return service.findTaskCodeByType(typeId);
	}

	@GetMapping("/task/findCode/{taskCode}")
	public List<TaskCodeBo> findTaskCodeByCode(@PathVariable("taskCode") String taskCode) {
		return service.findTaskCodeByCode(taskCode);
	}

	@PostMapping("/task/query")
	public ResourceResponse<TaskCodeBo> queryTaskCodes(@RequestBody ResourceRequest request) {
		return service.queryTaskCodes(request);
	}


	@PostMapping("/code/upload")
	public ResourceResponse<SparkCodeBo> uploadSparkCode(@RequestParam("files") MultipartFile[] files) {
		ResourceResponse<SparkCodeBo> response = new ResourceResponse<>();
		Optional.ofNullable(files).ifPresent(fs->{
			for (MultipartFile file : fs) {
				List<SparkCodeBo> codes = FormatHelper.fromResourceList(file.getResource(), SparkCodeBo.class);
				Optional.ofNullable(codes).ifPresent(cs->{
					cs.forEach(code->{
						response.addElement(service.saveSparkCode(code));
					});
				});
			}
		});
		return response;
	}

	@PostMapping("/task/upload")
	public ResourceResponse<TaskCodeBo> uploadTaskCode(@RequestParam("files") MultipartFile[] files) {
		ResourceResponse<TaskCodeBo> response = new ResourceResponse<>();
		Optional.ofNullable(files).ifPresent(fs->{
			for (MultipartFile file : fs) {
				List<TaskCodeBo> codes = FormatHelper.fromResourceList(file.getResource(), TaskCodeBo.class);
				Optional.ofNullable(codes).ifPresent(cs->{
					cs.forEach(code->{
						response.addElement(service.saveTaskCode(code));
					});
				});
			}
		});
		return response;
	}

	@Autowired
	public void setService(ResourcesRouteService service) {
		this.service = service;
	}
}
