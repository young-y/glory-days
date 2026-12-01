/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.spark.domain.core.service;

import com.glory.spark.domain.core.bo.SparkCodeBo;
import com.glory.spark.domain.core.bo.SparkTypeBo;
import com.glory.spark.domain.core.bo.TaskCodeBo;
import org.jspecify.annotations.NonNull;
import java.util.List;

/**
 * @author YY
 * @date 2026/11/11
 * @description: TODO
 */
public interface SparkResourceService {

    SparkCodeBo findBySparkCode(@NonNull String sparkCode, @NonNull String type);

    List<SparkCodeBo> findSparkCodes(@NonNull String sparkCode);

    SparkTypeBo findBySparkType(@NonNull String sparkType);
    List<TaskCodeBo> findTaskCodes(@NonNull String taskCode);

}
