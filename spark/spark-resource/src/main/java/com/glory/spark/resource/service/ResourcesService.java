/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.spark.resource.service;

import com.glory.spark.domain.core.bo.SparkCodeBo;
import com.glory.spark.domain.core.bo.SparkTypeBo;
import com.glory.spark.domain.core.bo.TaskCodeBo;
import com.glory.spark.resource.domain.bo.ResourceRequest;
import com.glory.spark.resource.domain.bo.ResourceResponse;
import jakarta.annotation.Nonnull;

import java.util.List;

/**
 * @author : YY
 * @date : 2026/1/12
 * @descprition :
 *
 */

public interface ResourcesService {
	// sparkCode
	SparkCodeBo saveSparkCode(@Nonnull SparkCodeBo sparkCodeBo);
	SparkCodeBo findSparkCode(@Nonnull Long listId);
	SparkCodeBo findSparkCode(@Nonnull String code, @Nonnull String type);
	List<SparkCodeBo> findSparkCodesByType(@Nonnull Long typeId);
	List<SparkCodeBo> findSparkCodesByCode(@Nonnull String code);
	ResourceResponse<SparkCodeBo> querySparkCodes(@Nonnull ResourceRequest request);
	default ResourceResponse<SparkCodeBo> deleteSparkCode(@Nonnull Long listId){
		return deleteSparkCode(listId,false);
	}
	ResourceResponse<SparkCodeBo> deleteSparkCode(@Nonnull Long listId, boolean physics);
	// sparkType
	SparkTypeBo saveSparkType(@Nonnull SparkTypeBo sparkTypeBo);
	SparkTypeBo findSparkType(@Nonnull Long listId);
	SparkTypeBo findSparkType(@Nonnull String type);
	ResourceResponse<SparkTypeBo> querySparkTypes(@Nonnull ResourceRequest request);
	default ResourceResponse<SparkTypeBo> deleteSparkType(@Nonnull Long listId){
		return deleteSparkType(listId,false);
	}
	ResourceResponse<SparkTypeBo> deleteSparkType(@Nonnull Long listId, boolean physics);
	// taskCode
	TaskCodeBo saveTaskCode(@Nonnull TaskCodeBo taskCodeBo);
	TaskCodeBo findTaskCode(@Nonnull Long listId);
	List<TaskCodeBo> findTaskCodeByCode(@Nonnull Long codeId);
	List<TaskCodeBo> findTaskCodeByType(@Nonnull Long typeId);
	List<TaskCodeBo> findTaskCodeByCode(@Nonnull String code);
	ResourceResponse<TaskCodeBo> queryTaskCodes(@Nonnull ResourceRequest request);
	default ResourceResponse<TaskCodeBo> deleteTaskCode(@Nonnull Long listId){
		return deleteTaskCode(listId,false);
	}
	ResourceResponse<TaskCodeBo> deleteTaskCode(@Nonnull Long listId,boolean physics);

}
