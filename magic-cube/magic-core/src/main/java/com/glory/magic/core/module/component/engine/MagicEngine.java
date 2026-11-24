/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.magic.core.module.component.engine;

import com.glory.foundation.basic.context.BaseContext;
import com.glory.foundation.basic.context.ScopedContext;
import com.glory.foundation.basic.domain.CompletableFutureWithScopedAdapter;
import com.glory.magic.core.domain.magic.MagicRequest;
import com.glory.magic.core.domain.magic.MagicResponse;
import jakarta.annotation.Nonnull;

import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;

/**
 * @author YY
 * @date 2026/9/15
 * @description: TODO
 */
public interface MagicEngine extends CompletableFutureWithScopedAdapter {

    <T,R>MagicResponse<R> execute(@Nonnull MagicRequest<T> request);

    default <T,R>MagicResponse<R> execute(@Nonnull String planCode,@Nonnull T data){
        return execute(MagicRequest.create(planCode,data));
    }

    @SuppressWarnings("preview")
    default <T,R>void executeAsync(@Nonnull MagicRequest<T> request,MagicCallback<MagicResponse<R>> callback){
        BaseContext baseContext = ScopedContext.APP_BASE.get();
        CompletableFuture<MagicResponse<R>> future = supplyAsyncWithCall(ScopedContext.APP_BASE, baseContext
                ,()-> execute(request), getExecutor());
        Optional.ofNullable(callback).ifPresent(c -> future.thenAccept(c::callback));
    }

    Executor getExecutor();
}
