/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.foundation.basic.domain;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.Supplier;

/**
 * @author YY
 * @date 2026/11/20
 * @description: TODO
 */
public interface CompletableFutureWithScopedAdapter {

    default <T> CompletableFuture<T> supplyAsyncWithCall(Supplier<T> callable, Executor executor){
        return CompletableFuture.supplyAsync(callable,executor);
    }

//    default <T, R,E extends Exception> CompletableFuture<T> supplyAsyncWithCall(ScopedValue<R> scopedKey, R scopedValue, ScopedValue.CallableOp<T,E> callable, Executor executor){
//        return CompletableFuture.supplyAsync(()->{
//            try {
//                return ScopedValue.where(scopedKey,scopedValue).call(callable);
//            } catch (Exception e) {
//                throw new RuntimeException(e);
//            }
//
//        }, executor);
//    }

    default <R> void supplyAsyncWithRun(Runnable runnable, Executor executor){
        CompletableFuture.runAsync(runnable, executor);
    }

//    default <R> void supplyAsyncWithRun(ScopedValue<R> scopedKey, R scopedValue, Runnable runnable, Executor executor){
//         CompletableFuture.runAsync(()-> ScopedValue.where(scopedKey,scopedValue).run(runnable), executor);
//    }
}
