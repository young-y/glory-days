/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.foundation.basic.context;

import org.springframework.util.Assert;

import java.util.Objects;

/**
 * @author YY
 * @date 2026/11/19
 * @description: TODO
 */
public final class ScopedContext{
    public static final String TRACE_ID = "traceId";
    public static final String AUTHORIZATION = "authorization";
    public static final String DESENSITIZE_ACTIVITY = "desensitizeActivity";

    public static final ScopedValue<BaseContext> APP_BASE = ScopedValue.newInstance();

    public static String getTenantCode(){
        Assert.isTrue(APP_BASE.isBound(), "APP_BASE is not bound.");
        return APP_BASE.get().user().getTenant().getCode();
    }
    public static String getAuthorization(){
        Assert.isTrue(APP_BASE.isBound(), "APP_BASE is not bound.");
        return getString(AUTHORIZATION);
    }
    public static Long getUserId(){
        Assert.isTrue(APP_BASE.isBound(), "APP_BASE is not bound.");
        return APP_BASE.get().user().getUserId();
    }
    public static String getTraceId(){
        Assert.isTrue(APP_BASE.isBound(), "APP_BASE is not bound.");
        return getString(TRACE_ID);
    }

    public static String getString(String  name){
        Object value = get(name);
        return Objects.isNull(value)?null:value.toString();
    }

    public static Boolean getBoolean(String  name, Boolean dv){
        Object value = get(name);
        return Objects.isNull(value)?dv:Boolean.valueOf(value.toString());
    }

    public static Integer getInteger(String  name, Integer dv){
        Object value = get(name);
        return Objects.isNull(value)?dv:Integer.valueOf(value.toString());
    }

    public static Long getLong(String  name, Long dv){
        Object value = get(name);
        return Objects.isNull(value)?dv:Long.valueOf(value.toString());
    }

    public static Double getDouble(String  name, Double dv){
        Object value = get(name);
        return Objects.isNull(value)?dv:Double.valueOf(value.toString());
    }

    public static Object get(String  name){
        Assert.isTrue(APP_BASE.isBound(), "APP_BASE is not bound.");
        return APP_BASE.get().properties().get(name);
    }


}

