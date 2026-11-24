/*
 * Copyright (c) 2025. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.spark.core.component.exception;


import com.glory.foundation.delegate.core.TenantDelegateAdapter;
import com.glory.foundation.delegate.domain.DelegateWrapper;
import com.glory.spark.core.component.base.SparkTypeSupport;
import com.glory.spark.core.component.base.TenantSupport;
import com.glory.spark.core.context.SparkContext;
import com.glory.spark.core.exception.SparkException;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * @author : YY
 * @date : 2025/10/28
 * @descprition :
 *
 */

public interface ExceptionCapture extends SparkTypeSupport {

    void handle(SparkException exception);

    default List<String> supportStrategies(){
        return List.of();
    }


    @Override
    default boolean accept(SparkContext<?> context) {
        return SparkTypeSupport.super.accept(context)
                && accept(DelegateWrapper.create(supportStrategies(),context.getExceptionStrategy()));
    }

    @Component
    @Order(Integer.MAX_VALUE)
    class Impl implements ExceptionCapture {

        @Override
        public void handle(SparkException exception) {

        }
    }

}
