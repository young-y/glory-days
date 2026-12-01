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
import org.jspecify.annotations.NonNull;

import java.util.List;

/**
 * @author : YY
 * @date : 2026/1/12
 * @descprition :
 *
 */

public interface ResourcesService {
	// sparkCode
	SparkCodeBo saveSparkCode(@NonNull SparkCodeBo sparkCodeBo);
	SparkCodeBo findSparkCode(@NonNull Long listId);
	SparkCodeBo findSparkCode(@NonNull String code, @NonNull String type);
	List<SparkCodeBo> findSparkCodesByType(@NonNull Long typeId);
	List<SparkCodeBo> findSparkCodesByCode(@NonNull String code);
	ResourceResponse<SparkCodeBo> querySparkCodes(@NonNull ResourceRequest request);
	default ResourceResponse<SparkCodeBo> deleteSparkCode(@NonNull Long listId){
		return deleteSparkCode(listId,false);
	}
	ResourceResponse<SparkCodeBo> deleteSparkCode(@NonNull Long listId, boolean physics);
	// sparkType
	SparkTypeBo saveSparkType(@NonNull SparkTypeBo sparkTypeBo);
	SparkTypeBo findSparkType(@NonNull Long listId);
	SparkTypeBo findSparkType(@NonNull String type);
	ResourceResponse<SparkTypeBo> querySparkTypes(@NonNull ResourceRequest request);
	default ResourceResponse<SparkTypeBo> deleteSparkType(@NonNull Long listId){
		return deleteSparkType(listId,false);
	}
	ResourceResponse<SparkTypeBo> deleteSparkType(@NonNull Long listId, boolean physics);
	// taskCode
	TaskCodeBo saveTaskCode(@NonNull TaskCodeBo taskCodeBo);
	TaskCodeBo findTaskCode(@NonNull Long listId);
	List<TaskCodeBo> findTaskCodeByCode(@NonNull Long codeId);
	List<TaskCodeBo> findTaskCodeByType(@NonNull Long typeId);
	List<TaskCodeBo> findTaskCodeByCode(@NonNull String code);
	ResourceResponse<TaskCodeBo> queryTaskCodes(@NonNull ResourceRequest request);
	default ResourceResponse<TaskCodeBo> deleteTaskCode(@NonNull Long listId){
		return deleteTaskCode(listId,false);
	}
	ResourceResponse<TaskCodeBo> deleteTaskCode(@NonNull Long listId,boolean physics);

}
