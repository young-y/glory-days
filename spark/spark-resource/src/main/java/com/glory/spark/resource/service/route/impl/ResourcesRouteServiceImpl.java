/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.spark.resource.service.route.impl;


import com.glory.foundation.client.router.AbstractRouteService;
import com.glory.foundation.client.router.ServiceRouter;
import com.glory.spark.domain.core.bo.SparkCodeBo;
import com.glory.spark.domain.core.bo.SparkTypeBo;
import com.glory.spark.domain.core.bo.TaskCodeBo;
import com.glory.spark.resource.domain.bo.ResourceRequest;
import com.glory.spark.resource.domain.bo.ResourceResponse;
import com.glory.spark.resource.service.ResourcesService;
import com.glory.spark.resource.service.route.ResourcesRouteService;
import jakarta.annotation.Nonnull;
import jakarta.annotation.Resource;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author : YY
 * @date : 2026/1/12
 * @descprition :
 *
 */
@Service
public class ResourcesRouteServiceImpl extends AbstractRouteService<ResourcesService> implements ResourcesRouteService {

	/**
	 * @param sparkCodeBo
	 * @return
	 */
	@Override
	public SparkCodeBo saveSparkCode(@NonNull SparkCodeBo sparkCodeBo) {
		return select().saveSparkCode(sparkCodeBo);
	}

	@Override
	public SparkCodeBo findSparkCode(@NonNull Long listId) {
		return select().findSparkCode(listId);
	}

	@Override
	public SparkCodeBo findSparkCode(@NonNull String code, @Nonnull String type) {
		return select().findSparkCode(code,type );
	}

	@Override
	public List<SparkCodeBo> findSparkCodesByCode(@NonNull String code) {
		return select().findSparkCodesByCode(code);
	}

	@Override
	public List<SparkCodeBo> findSparkCodesByType(@NonNull Long typeId) {
		return select().findSparkCodesByType(typeId);
	}

	@Override
	public ResourceResponse<SparkCodeBo> querySparkCodes(@NonNull ResourceRequest request) {
		return select().querySparkCodes(request);
	}

	@Override
	public ResourceResponse<SparkCodeBo> deleteSparkCode(@NonNull Long listId, boolean physics) {
		return select().deleteSparkCode(listId,physics);
	}

	@Override
	public SparkTypeBo saveSparkType(@NonNull SparkTypeBo sparkTypeBo) {
		return select().saveSparkType(sparkTypeBo);
	}

	@Override
	public SparkTypeBo findSparkType(@NonNull Long listId) {
		return select().findSparkType(listId);
	}

	@Override
	public SparkTypeBo findSparkType(@NonNull String type) {
		return select().findSparkType(type);
	}

	@Override
	public ResourceResponse<SparkTypeBo> querySparkTypes(@NonNull ResourceRequest request) {
		return select().querySparkTypes(request);
	}

	@Override
	public ResourceResponse<SparkTypeBo> deleteSparkType(@NonNull Long listId, boolean physics) {
		return select().deleteSparkType(listId,physics);
	}

	@Override
	public TaskCodeBo saveTaskCode(@NonNull TaskCodeBo taskCodeBo) {
		return select().saveTaskCode(taskCodeBo);
	}

	@Override
	public TaskCodeBo findTaskCode(@NonNull Long listId) {
		return select().findTaskCode(listId);
	}

	@Override
	public List<TaskCodeBo> findTaskCodeByCode(@NonNull Long codeId) {
		return select().findTaskCodeByCode(codeId);
	}

	@Override
	public List<TaskCodeBo> findTaskCodeByType(@NonNull Long typeId) {
		return select().findTaskCodeByType(typeId);
	}


	@Override
	public List<TaskCodeBo> findTaskCodeByCode(@NonNull String code) {
		return select().findTaskCodeByCode(code);
	}

	@Override
	public ResourceResponse<TaskCodeBo> queryTaskCodes(@NonNull ResourceRequest request) {
		return select().queryTaskCodes(request);
	}

	@Override
	public ResourceResponse<TaskCodeBo> deleteTaskCode(@NonNull Long listId, boolean physics) {
		return select().deleteTaskCode(listId,physics);
	}

	@Override
	@Resource(name = "resourceHelper")
	public void setRouter(ServiceRouter router) {
		this.router = router;
	}
}
