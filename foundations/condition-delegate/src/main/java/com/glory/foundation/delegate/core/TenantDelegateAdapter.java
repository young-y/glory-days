/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */
package com.glory.foundation.delegate.core;

import com.glory.foundation.basic.context.ScopedContext;
import com.glory.foundation.delegate.domain.DelegateContext;
import com.glory.foundation.delegate.domain.DelegateWrapper;
import org.springframework.util.StringUtils;

import java.util.List;

/**
 * @author YY
 * @date 2026/6/15
 * @description: TODO
 */
public interface TenantDelegateAdapter<T extends DelegateContext> extends DelegateAdapter<T>{

    default List<String> supportTenants(){
        return List.of();
    }

    @Override
    default boolean accept(T context){
        String tenant = context.getTenant();
        if (!StringUtils.hasLength( tenant)){
            tenant = ScopedContext.getTenantCode();
        }
        return accept(new DelegateWrapper(supportTenants(), tenant));
    }

}
