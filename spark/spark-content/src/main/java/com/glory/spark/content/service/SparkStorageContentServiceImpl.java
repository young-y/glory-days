/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.spark.content.service;

import com.glory.spark.content.service.route.SparkContentRouteService;
import com.glory.spark.domain.content.bo.SparkContentBo;
import com.glory.spark.domain.content.service.StorageContentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author YY
 * @date 2026/11/17
 * @description: TODO
 */
@Service
public class SparkStorageContentServiceImpl implements StorageContentService {
    private SparkContentRouteService routeService;
    @Override
    public SparkContentBo storage(SparkContentBo content) {
        return routeService.saveAndUpdate(content);
    }

    @Autowired
    public void setRouteService(SparkContentRouteService routeService) {
        this.routeService = routeService;
    }
}
