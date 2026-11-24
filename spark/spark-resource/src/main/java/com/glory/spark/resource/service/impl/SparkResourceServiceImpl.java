/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.spark.resource.service.impl;

import com.glory.spark.domain.core.bo.SparkCodeBo;
import com.glory.spark.domain.core.bo.SparkTypeBo;
import com.glory.spark.domain.core.bo.TaskCodeBo;
import com.glory.spark.domain.core.service.SparkResourceService;
import com.glory.spark.resource.service.route.ResourcesRouteService;
import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author YY
 * @date 2026/11/11
 * @description: TODO
 */
@Service
public class SparkResourceServiceImpl implements SparkResourceService {
    private ResourcesRouteService routeService;
    @Override
    public SparkCodeBo findBySparkCode(@NonNull String sparkCode, @NonNull String type) {
        return routeService.findSparkCode(sparkCode, type);
    }

    @Override
    public List<SparkCodeBo> findSparkCodes(@NonNull String sparkCode) {
        return routeService.findSparkCodesByCode(sparkCode);
    }

    @Override
    public SparkTypeBo findBySparkType(@NonNull String sparkType) {
        return routeService.findSparkType(sparkType);
    }

    @Override
    public List<TaskCodeBo> findTaskCodes(@NonNull String taskCode) {
        return routeService.findTaskCodeByCode(taskCode);
    }

    @Autowired
    public void setRouteService(ResourcesRouteService routeService) {
        this.routeService = routeService;
    }
}
