/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.spark.app.example.assembler;

import com.glory.foundation.basic.context.AppContext;
import com.glory.spark.app.example.domain.SparkRequest;
import com.glory.spark.core.component.assembler.ContentTaskAssembler;
import com.glory.spark.domain.content.bo.SparkContentBo;
import com.glory.spark.core.component.assembler.TaskAssembler;
import com.glory.spark.core.context.SparkContext;
import com.glory.spark.core.domain.SparkResult;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * @author YY
 * @date 2026/11/17
 * @description: TODO
 */
@Component
public class TestTask3Assembler extends ContentTaskAssembler<Object> {
    @Override
    public SparkResult<SparkContentBo> assemble(SparkContext<Object> context) {
        SparkContentBo content = buildContent(context);
        SparkResult<SparkContentBo> result = SparkResult.Success(context);
        result.addElement(content);
        Object obj = context.getContext();
        if (obj instanceof SparkRequest  request){
            content.setContent(request.getData());
        }
        return result;
    }
    @Override
    public List<String> supportTasks() {
        return List.of("shangcheng1");
    }
}
