/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.spark.core.component.provider.impl;

import com.glory.spark.core.component.provider.TypeProvider;
import com.glory.spark.core.context.SparkContext;
import com.glory.spark.core.domain.SparkCodeSpec;
import com.glory.spark.domain.core.bo.SparkCodeBo;
import com.glory.spark.domain.core.service.SparkResourceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.Assert;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * @author YY
 * @date 2026/11/16
 * @description: TODO
 */
@Component
public class SparkResourceProvider implements TypeProvider {
    private SparkResourceService resourceService;
    @Override
    public <T> List<SparkCodeSpec> provide(SparkContext<T> context) {
        Assert.hasLength(context.getSparkCode(),"sparkCode can not be null");
        List<SparkCodeBo> sparkCodes = resourceService.findSparkCodes(context.getSparkCode());
        List<SparkCodeSpec> types = new ArrayList<>();
        Optional.ofNullable(sparkCodes).ifPresent(codes -> codes.forEach(code -> {
            types.add(SparkCodeSpec.create( code).setContext(context));
        }));
        return types;
    }

    @Autowired
    public void setResourceService(SparkResourceService resourceService) {
        this.resourceService = resourceService;
    }
}
