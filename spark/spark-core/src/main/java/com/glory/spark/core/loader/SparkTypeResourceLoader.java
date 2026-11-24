/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.spark.core.loader;

import com.glory.foundation.data.model.resource.JsonResourceLoader;
import com.glory.spark.domain.core.bo.SparkTypeBo;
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
@Order(5)
public class SparkTypeResourceLoader extends JsonResourceLoader<SparkTypeBo> {
    @Value("${spark.resource.spark-type.path:classpath:/spark/type/*.json}")
    private String resourcePath;
    private SparkExplorer sparkExplorer;
    @Override
    protected void handleResources(List<SparkTypeBo> resources) {
        Optional.ofNullable(resources)
                .ifPresent(rs->rs.forEach(r->sparkExplorer.registerSparkType(r)));
    }

    @Override
    public String getResourcePath() {
        return resourcePath;
    }

    @Override
    protected boolean multiple() {
        return true;
    }

    @Autowired
    public void setSparkExplorer(SparkExplorer sparkExplorer) {
        this.sparkExplorer = sparkExplorer;
    }
}
