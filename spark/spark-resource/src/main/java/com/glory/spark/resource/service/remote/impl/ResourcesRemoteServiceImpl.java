/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.spark.resource.service.remote.impl;


import com.glory.foundation.client.restclient.domain.HttpRequestSpec;
import com.glory.foundation.client.restclient.domain.HttpURISpec;
import com.glory.foundation.client.restclient.service.AbstractRestClientService;
import com.glory.spark.domain.core.bo.SparkCodeBo;
import com.glory.spark.domain.core.bo.SparkTypeBo;
import com.glory.spark.domain.core.bo.TaskCodeBo;
import com.glory.spark.resource.domain.bo.ResourceRequest;
import com.glory.spark.resource.domain.bo.ResourceResponse;
import com.glory.spark.resource.helper.ResourceHelper;
import com.glory.spark.resource.service.remote.ResourcesRemoteService;
import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author : YY
 * @date : 2026/1/12
 * @descprition :
 *
 */
@Service
public class ResourcesRemoteServiceImpl extends AbstractRestClientService implements ResourcesRemoteService {
	private static  final String SPARK_HTTP_HOST = "spark.http.host.";
	private ResourceHelper helper;
	// sparkCode
	@Value("${spark.http.resource.code.save}")
	private String saveSparkCode;
	@Value("${spark.http.resource.code.delete}")
	private String deleteSparkCode;
	@Value("${spark.http.resource.code.findById}")
	private String findCodeById;
	@Value("${spark.http.resource.code.findByCode}")
	private String findCodeByCode;
	@Value("${spark.http.resource.code.findByType}")
	private String findCodeByType;
	@Value("${spark.http.resource.code.findCode}")
	private String findCode;
	@Value("${spark.http.resource.code.query}")
	private String codeQuery;
	// query
	@Value("${spark.http.resource.find.types}")
	private String findSparkTypes;
	@Value("${spark.http.resource.find.codes")
	private String findTaskCodes;
	@Value("${spark.http.resource.find.codes}")
	private String findSparkTasks;
	//sparkType
	@Value("${spark.http.resource.type.save}")
	private String saveSparkType;
	@Value("${spark.http.resource.type.delete}")
	private String deleteSparkType;
	@Value("${spark.http.resource.type.query}")
	private String typeQuery;
	@Value("${spark.http.resource.type.findByType}")
	private String findTypeByType;
	@Value("${spark.http.resource.type.findById}")
	private String findTypeById;
	//taskCode
	@Value("${spark.http.resource.task.save}")
	private String saveTaskCode;
	@Value("${spark.http.resource.task.delete}")
	private String deleteTaskCode;
	@Value("${spark.http.resource.task.findById}")
	private String findTaskById;
	@Value("${spark.http.resource.task.findByCode}")
	private String findTaskByCode;
	@Value("${spark.http.resource.task.findByType}")
	private String findTaskByType;
	@Value("${spark.http.resource.task.findCode}")
	private String findTaskCode;
	@Value("${spark.http.resource.task.query}")
	private String taskQuery;

	/**
	 * @param sparkCodeBo
	 * @return
	 */
	@Override
	public SparkCodeBo saveSparkCode(@NonNull SparkCodeBo sparkCodeBo) {
		HttpRequestSpec<SparkCodeBo> requestSpec = HttpRequestSpec.Builder.POST()
				.request(sparkCodeBo)
				.httpUri(HttpURISpec.Builder.http()
						.environment(environment)
						.host(buildKey(SPARK_HTTP_HOST, helper.targetAppName()), helper.targetAppName())
						.path(saveSparkCode)
						.build())
				.build(SparkCodeBo.class);
		return exchange(requestSpec);
	}

	@Override
	public SparkCodeBo findSparkCode(@NonNull Long listId) {
		HttpRequestSpec<SparkCodeBo> requestSpec = HttpRequestSpec.Builder.GET()
				.httpUri(HttpURISpec.Builder.http()
						.environment(environment)
						.host(buildKey(SPARK_HTTP_HOST, helper.targetAppName()), helper.targetAppName())
						.path(findCodeById)
						.uriVariable("listId", listId)
						.build())
				.build(SparkCodeBo.class);
		return exchange(requestSpec);
	}

	@Override
	public SparkCodeBo findSparkCode(@NonNull String code, @NonNull String type) {
		return exchange(HttpRequestSpec.Builder.GET()
				.httpUri(HttpURISpec.Builder.http()
						.environment( environment)
						.host(buildKey(SPARK_HTTP_HOST, helper.targetAppName()), helper.targetAppName())
						.path(findCode)
						.uriVariable("code", code)
						.uriVariable("type", type)
						.build())
				.build(SparkCodeBo.class));
	}

	@Override
	public List<SparkCodeBo> findSparkCodesByType(@NonNull Long typeId) {
		return exchange(HttpRequestSpec.Builder.GET()
				.httpUri(HttpURISpec.Builder.http()
						.environment(environment)
						.host(buildKey(SPARK_HTTP_HOST, helper.targetAppName()), helper.targetAppName())
						.path(findCodeByType)
						.uriVariable("typeId", typeId)
						.build())
				.build(new ParameterizedTypeReference<List<SparkCodeBo>>(){}));
	}

	@Override
	public List<SparkCodeBo> findSparkCodesByCode(@NonNull String code) {
		return exchange(HttpRequestSpec.Builder.GET()
				.httpUri(HttpURISpec.Builder.http()
						.environment( environment)
						.host(buildKey(SPARK_HTTP_HOST, helper.targetAppName()), helper.targetAppName())
						.path(findCodeByCode)
						.uriVariable("code", code)
						.build())
				.build(new ParameterizedTypeReference<List<SparkCodeBo>>(){}));
	}

	@Override
	public ResourceResponse<SparkCodeBo> querySparkCodes(@NonNull ResourceRequest request) {
		return exchange(HttpRequestSpec.Builder.POST()
				.request( request)
				.httpUri(HttpURISpec.Builder.http()
						.environment( environment)
						.host(buildKey(SPARK_HTTP_HOST, helper.targetAppName()), helper.targetAppName())
						.path(codeQuery)
						.build())
				.build(new ParameterizedTypeReference<ResourceResponse<SparkCodeBo>>(){}));
	}

	@Override
	public ResourceResponse<SparkCodeBo> deleteSparkCode(@NonNull Long listId, boolean physics) {
		return exchange(HttpRequestSpec.Builder.POST()
				.httpUri(HttpURISpec.Builder.http()
						.environment( environment)
						.host(buildKey(SPARK_HTTP_HOST, helper.targetAppName()), helper.targetAppName())
						.path(deleteSparkCode)
						.uriVariable("listId", listId)
						.uriVariable("physics", physics)
						.build())
				.build(new ParameterizedTypeReference<ResourceResponse<SparkCodeBo>>() {}));
	}

	/**
	 * @param sparkTypeBo
	 * @return
	 */
	@Override
	public SparkTypeBo saveSparkType(@NonNull SparkTypeBo sparkTypeBo) {
		return exchange(HttpRequestSpec.Builder.POST()
				.request(sparkTypeBo)
				.httpUri(HttpURISpec.Builder.http()
						.environment(environment)
						.host(buildKey(SPARK_HTTP_HOST, helper.targetAppName()), helper.targetAppName())
						.path(saveSparkType)
						.build())
				.build(SparkTypeBo.class));
	}

	@Override
	public SparkTypeBo findSparkType(@NonNull Long listId) {
		return exchange(HttpRequestSpec.Builder.GET()
				.httpUri(HttpURISpec.Builder.http()
						.environment( environment)
						.host(buildKey(SPARK_HTTP_HOST, helper.targetAppName()), helper.targetAppName())
						.path(findTypeById)
						.uriVariable("listId", listId)
						.build())
				.build(SparkTypeBo.class));
	}

	@Override
	public SparkTypeBo findSparkType(@NonNull String type) {
		return exchange(HttpRequestSpec.Builder.GET()
				.httpUri(HttpURISpec.Builder.http()
						.environment( environment)
						.host(buildKey(SPARK_HTTP_HOST, helper.targetAppName()), helper.targetAppName())
						.path(findTypeByType)
						.uriVariable("type", type)
//						.uriVariable("tenant", tenant)
						.build())
				.build(SparkTypeBo.class));
	}

	@Override
	public ResourceResponse<SparkTypeBo> querySparkTypes(@NonNull ResourceRequest request) {
		return exchange(HttpRequestSpec.Builder.POST()
				.request( request)
				.httpUri(HttpURISpec.Builder.http()
						.environment( environment)
						.host(buildKey(SPARK_HTTP_HOST, helper.targetAppName()), helper.targetAppName())
						.path(typeQuery)
						.build())
				.build(new ParameterizedTypeReference<ResourceResponse<SparkTypeBo>>(){}));
	}

	@Override
	public ResourceResponse<SparkTypeBo> deleteSparkType(@NonNull Long listId, boolean physics) {
		return exchange(HttpRequestSpec.Builder.POST()
				.httpUri(HttpURISpec.Builder.http()
						.environment(environment)
						.host(buildKey(SPARK_HTTP_HOST, helper.targetAppName()), helper.targetAppName())
						.path(deleteSparkType)
						.uriVariable("listId", listId)
						.uriVariable("physics", physics)
						.build())
				.build(new ParameterizedTypeReference<ResourceResponse<SparkTypeBo>>() {}));
	}

	/**
	 * @param taskCodeBo
	 * @return
	 */
	@Override
	public TaskCodeBo saveTaskCode(@NonNull TaskCodeBo taskCodeBo) {
		return exchange(HttpRequestSpec.Builder.POST()
				.request(taskCodeBo)
				.httpUri(HttpURISpec.Builder.http()
						.environment( environment)
						.host(buildKey(SPARK_HTTP_HOST, helper.targetAppName()), helper.targetAppName())
						.path(saveTaskCode)
						.build())
				.build(TaskCodeBo.class));
	}

	@Override
	public TaskCodeBo findTaskCode(@NonNull Long listId) {
		return exchange(HttpRequestSpec.Builder.GET()
				.httpUri(HttpURISpec.Builder.http()
						.environment( environment)
						.host(buildKey(SPARK_HTTP_HOST, helper.targetAppName()), helper.targetAppName())
						.path(findTaskById)
						.uriVariable("listId", listId)
						.build())
				.build(TaskCodeBo.class));
	}


	@Override
	public List<TaskCodeBo> findTaskCodeByCode(@NonNull Long codeId) {
		return exchange(HttpRequestSpec.Builder.GET()
				.httpUri(HttpURISpec.Builder.http()
						.environment( environment)
						.host(buildKey(SPARK_HTTP_HOST, helper.targetAppName()), helper.targetAppName())
						.path(findTaskByCode)
						.uriVariable("codeId", codeId)
						.build())
				.build(new ParameterizedTypeReference<List<TaskCodeBo>>(){}));
	}

	@Override
	public List<TaskCodeBo> findTaskCodeByType(@NonNull Long typeId) {
		return exchange(HttpRequestSpec.Builder.GET()
				.httpUri(HttpURISpec.Builder.http()
						.environment( environment)
						.host(buildKey(SPARK_HTTP_HOST, helper.targetAppName()), helper.targetAppName())
						.path(findTaskByType)
						.uriVariable("typeId", typeId)
						.build())
				.build(new ParameterizedTypeReference<List<TaskCodeBo>>(){}));
	}

	@Override
	public ResourceResponse<TaskCodeBo> queryTaskCodes(@NonNull ResourceRequest request) {
		return exchange(HttpRequestSpec.Builder.POST()
				.request( request)
				.httpUri(HttpURISpec.Builder.http()
						.environment( environment)
						.host(buildKey(SPARK_HTTP_HOST, helper.targetAppName()), helper.targetAppName())
						.path(taskQuery)
						.build())
				.build(new ParameterizedTypeReference<ResourceResponse<TaskCodeBo>>(){}));
	}

	@Override
	public ResourceResponse<TaskCodeBo> deleteTaskCode(@NonNull Long listId, boolean physics) {
		return exchange(HttpRequestSpec.Builder.POST()
				.httpUri(HttpURISpec.Builder.http()
						.environment( environment)
						.host(buildKey(SPARK_HTTP_HOST, helper.targetAppName()), helper.targetAppName())
						.path(deleteTaskCode)
						.uriVariable("listId", listId)
						.uriVariable("physics", physics)
						.build())
				.build(new ParameterizedTypeReference<ResourceResponse<TaskCodeBo>>() {}));
	}

	@Override
	public List<TaskCodeBo> findTaskCodeByCode(@NonNull String code) {
		return exchange(HttpRequestSpec.Builder.GET()
				.httpUri(HttpURISpec.Builder.http()
						.environment( environment)
						.host(buildKey(SPARK_HTTP_HOST, helper.targetAppName()), helper.targetAppName())
						.path(findTaskCode)
						.build())
				.build(new ParameterizedTypeReference<List<TaskCodeBo>>(){}));
	}

	@Autowired
	public void setHelper(ResourceHelper helper) {
		this.helper = helper;
	}
}
