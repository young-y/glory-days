/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.spark.core.loader;

import com.glory.foundation.data.model.resource.JsonResourceLoader;
import com.glory.spark.domain.core.bo.SparkCodeBo;
import com.glory.spark.core.helper.SparkExplorer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 * @author YY
 * @date 2026/11/16
 * @description: TODO
 */
@Component
@Order(10)
public class SparkCodeResourceLoader extends JsonResourceLoader<SparkCodeBo> {
    @Value("${spark.resource.spark-code.path:classpath:/spark/code/*.json}")
    private String resourcePath;
    private SparkExplorer sparkExplorer;

    @Override
    protected void handleResources(List<SparkCodeBo> resources) {
        Optional.ofNullable(resources).ifPresent(sparkExplorer::registerSparkCodes);
    }

    @Override
    protected boolean multiple() {
        return true;
    }

    @Override
    protected String getResourcePath() {
        return resourcePath;
    }

    @Autowired
    public void setSparkExplorer(SparkExplorer sparkExplorer) {
        this.sparkExplorer = sparkExplorer;
    }
}
