/*
 * Copyright (c) 2025. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.spark.core.launcher;


import com.glory.foundation.basic.context.BaseContext;
import com.glory.foundation.basic.context.ScopedContext;
import com.glory.foundation.basic.domain.CompletableFutureWithScopedAdapter;
import com.glory.spark.core.context.SparkContext;
import com.glory.spark.core.domain.SparkResult;
import jakarta.annotation.Nonnull;

import java.util.concurrent.Executor;

/**
 * @author : YY
 * @date : 2025/10/29
 * @descprition :
 *
 */
@SuppressWarnings("preview")
public interface SparkLauncher extends CompletableFutureWithScopedAdapter {

    <E,T>SparkResult<E> transmit(SparkContext<T> context);

    default <E,T>SparkResult<E> transmit(@Nonnull String sparkCode, T context){
        SparkContext<T> sparkContext = new SparkContext<>();
        sparkContext.setSparkCode(sparkCode)
                .setContext(context);
        return transmit(sparkContext);
    }

    default <T>void asyncTransmit(SparkContext<T> context){
        BaseContext baseContext = ScopedContext.APP_BASE.get();
        supplyAsyncWithRun(ScopedContext.APP_BASE,baseContext,()->transmit(context),getExecutor());
    }

    default <T>void asyncTransmit(String sparkCode,T context){
        BaseContext baseContext = ScopedContext.APP_BASE.get();
        supplyAsyncWithRun(ScopedContext.APP_BASE,baseContext,()->transmit(sparkCode,context),getExecutor());
    }

    Executor getExecutor();
}
