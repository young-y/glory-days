/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.spark.core.component.assembler;

import com.glory.foundation.basic.context.AppContext;
import com.glory.foundation.basic.context.ScopedContext;
import com.glory.spark.core.context.SparkContext;
import com.glory.spark.domain.content.bo.SparkContentBo;

import java.util.Optional;

/**
 * @author YY
 * @date 2026/11/18
 * @description: TODO
 */
public abstract class ContentTaskAssembler<T> implements TaskAssembler<T, SparkContentBo>{

    protected SparkContentBo buildContent(SparkContext<T> context) {
        SparkContentBo contentBo = new SparkContentBo();
        contentBo.setModule(1);
        contentBo.setSerialId(context.getSerialId());
        contentBo.setSource(context.getSource().getValue());
        contentBo.setSparkCode(context.getSparkCode());
        contentBo.setTenant(ScopedContext.getTenantCode());
        contentBo.setStatus(0);
        contentBo.setTaskCode(context.getTaskCode());
        contentBo.setType(context.getType());
        Optional.ofNullable(context.getTaskSpec().getTaskCodeBo()).ifPresent(taskCodeBo -> {
            contentBo.setName(taskCodeBo.getName());
            contentBo.setDescription(taskCodeBo.getDescription());
            contentBo.setTemplateCode(taskCodeBo.getTemplateCode());
            contentBo.setCategory(taskCodeBo.getCategory());
        });
        return contentBo;
    }
}
