/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.foundation.basic.context;

import org.springframework.util.Assert;

import java.lang.ScopedValue;

/**
 * @author YY
 * @date 2026/11/19
 * @description: TODO
 */
@SuppressWarnings("preview")
public final class ScopedContext {

    public static final ScopedValue<BaseContext> APP_BASE = ScopedValue.newInstance();

    public static String getTenantCode(){
        Assert.isTrue(APP_BASE.isBound(), "APP_BASE is not bound.");
        return APP_BASE.get().tenant().getCode();
    }
    public static String getAuthorization(){
        Assert.isTrue(APP_BASE.isBound(), "APP_BASE is not bound.");
        return APP_BASE.get().authorization();
    }
    public static Long getUserId(){
        Assert.isTrue(APP_BASE.isBound(), "APP_BASE is not bound.");
        return APP_BASE.get().user().getUserId();
    }
    public static String getTraceId(){
        Assert.isTrue(APP_BASE.isBound(), "APP_BASE is not bound.");
        return APP_BASE.get().traceId();
    }

}

