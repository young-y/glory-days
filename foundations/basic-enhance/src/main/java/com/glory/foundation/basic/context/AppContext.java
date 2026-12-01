/*
 * Copyright (c) 2025. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.foundation.basic.context;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.UUID;

/**
 * @author : YY
 * @date : 2025/11/8
 * @descprition :
 *
 */

public final class AppContext {

    public static final String GLORY_CONTEXT = "GLORY_CONTEXT";
    public static void setContext(BaseContext baseContext){
        GloryThreadContextHolder.set(GLORY_CONTEXT,baseContext);
    }

    public static BaseContext getContext(){
        return GloryThreadContextHolder.get(GLORY_CONTEXT,null);
    }

    public static String getTenantCode(){
        BaseContext context = getContext();
        if (null != context){
            BaseTenant baseTenant = context.tenant();
            if (null != baseTenant){
                return baseTenant.getCode();
            }
        }
        return null;
    }


    public static Long getUserId(){
        BaseContext context = getContext();
        if (null != context){
            BaseUser user = context.user();
            if (null != user){
                return user.getUserId();
            }
        }
        return null;
    }

	public static String getTraceId(){
        BaseContext context = getContext();
        if (null != context){
            return context.traceId();
        }
		return null;
	}

    public static String getAuthorization(){
        BaseContext context = getContext();
        if (null != context){
            return context.authorization();
        }
        return null;
    }

	public static  void set(String key,Object value){
		GloryThreadContextHolder.set(key,value);
	}

	public static <T> T get(String key,T dv){
		return GloryThreadContextHolder.get(key, dv);
	}

    public static void clear(){
        GloryThreadContextHolder.clear();
    }
}
