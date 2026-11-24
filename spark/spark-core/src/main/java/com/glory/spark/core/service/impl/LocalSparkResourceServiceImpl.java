/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.spark.core.service.impl;

import com.glory.spark.domain.core.bo.SparkCodeBo;
import com.glory.spark.domain.core.bo.SparkTypeBo;
import com.glory.spark.domain.core.bo.TaskCodeBo;
import com.glory.spark.core.helper.SparkExplorer;
import com.glory.spark.domain.core.service.SparkResourceService;
import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

/**
 * @author YY
 * @date 2026/11/11
 * @description: TODO
 */
public class LocalSparkResourceServiceImpl implements SparkResourceService {
    private SparkExplorer sparkExplorer;
    @Override
    public SparkCodeBo findBySparkCode(@NonNull String sparkCode, @NonNull String type) {
        return sparkExplorer.findSparkCodes(sparkCode)
                .stream()
                .filter(s->s.getSparkType().getType().equals(type))
                .findFirst().orElse(null);
    }

    @Override
    public List<SparkCodeBo> findSparkCodes(@NonNull String sparkCode) {
        return sparkExplorer.findSparkCodes(sparkCode);
    }

    @Override
    public SparkTypeBo findBySparkType(@NonNull String sparkType) {
        return sparkExplorer.findSparkType(sparkType);
    }

    @Override
    public List<TaskCodeBo> findTaskCodes(@NonNull String sparkCode) {
        return sparkExplorer.findTaskCodes(sparkCode);
    }

    @Autowired
    public void setSparkExplorer(SparkExplorer sparkExplorer) {
        this.sparkExplorer = sparkExplorer;
    }
}
