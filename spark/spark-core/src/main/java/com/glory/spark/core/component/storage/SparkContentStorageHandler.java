/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.spark.core.component.storage;

import com.glory.foundation.basic.formater.FormatHelper;
import com.glory.spark.core.domain.SparkResult;
import com.glory.spark.domain.content.bo.SparkContentBo;
import com.glory.spark.domain.content.service.StorageContentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 * @author YY
 * @date 2026/11/17
 * @description: TODO
 */
@Component
@Order(9)
@ConditionalOnProperty(name = "spark.storage.content.enabled",havingValue = "true",matchIfMissing = true)
public class SparkContentStorageHandler implements StorageHandler<SparkContentBo>{
    private final Logger logger = LoggerFactory.getLogger(getClass());
    private StorageContentService storageService;
    @Override
    public void stored(SparkResult<SparkContentBo> result) {
        Optional.ofNullable(result.getElements()).ifPresent(elements -> {
            elements.forEach(e -> {
                SparkContentBo bo = storageService.storage(e);
                BeanUtils.copyProperties(bo,e);
            });
        });
        logger.debug(">>Storage[{}-{}] content= {}",result.getContext().getSparkCode(),
                result.getContext().getTaskCode(), FormatHelper.toJson(result.getElements()));
    }

    @Autowired
    public void setStorageService(StorageContentService storageService) {
        this.storageService = storageService;
    }
}
