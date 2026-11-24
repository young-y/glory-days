/*
 * Copyright (c) 2025. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.spark.core.component.filter.strategy;


import com.glory.spark.core.component.base.SparkTypeSupport;
import com.glory.spark.core.component.base.TenantSupport;
import com.glory.spark.core.context.SparkContext;
import com.glory.spark.core.domain.type.RetryStrategy;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

/**
 * @author : YY
 * @date : 2025/11/6
 * @descprition :
 *
 */

public interface StrategyFilter extends SparkTypeSupport {

    <T>boolean filter(SparkContext<T> context);

    default RetryStrategy supportStrategy(){
        return null;
    }

    @Override
    default boolean accept(SparkContext<?> context) {
        RetryStrategy strategy = supportStrategy();
        return SparkTypeSupport.super.accept(context)
                &&(null == strategy ||context.getRetryStrategy() == strategy);
    }

    @Component
    @Order(Integer.MAX_VALUE)
    class Impl implements StrategyFilter{
        @Override
        public <T> boolean filter(SparkContext<T> context) {
            return true;
        }
    }
}
