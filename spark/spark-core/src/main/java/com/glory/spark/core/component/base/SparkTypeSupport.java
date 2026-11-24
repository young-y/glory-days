/*
 * Copyright (c) 2025. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.spark.core.component.base;


import com.glory.foundation.delegate.core.ConditionDelegateAdapter;
import com.glory.foundation.delegate.domain.DelegateContext;
import com.glory.foundation.delegate.domain.DelegateWrapper;
import com.glory.spark.core.context.SparkContext;

import java.util.List;

/**
 * @author : YY
 * @date : 2025/10/28
 * @descprition :
 *
 */

public interface SparkTypeSupport extends ConditionDelegateAdapter<SparkContext<?>> {

    default List<String> supportTypes(){
        return List.of();
    }

    @Override
    default boolean accept(SparkContext<?> context) {
        return ConditionDelegateAdapter.super.accept(context)
                &&accept(new DelegateWrapper(supportTypes(), context.getType()));
    }

}
