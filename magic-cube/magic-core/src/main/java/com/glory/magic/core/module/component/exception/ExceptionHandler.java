/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.magic.core.module.component.exception;

import com.glory.foundation.delegate.domain.DelegateWrapper;
import com.glory.magic.core.domain.context.MagicContext;
import com.glory.magic.domain.exception.MagicException;
import com.glory.magic.core.module.component.MagicAdapter;
import org.jspecify.annotations.NonNull;

import java.util.List;

/**
 * @author YY
 * @date 2026/10/6
 * @description: TODO
 */
public interface ExceptionHandler extends MagicAdapter {

    void handle(@NonNull MagicException e);

    List<String> supportStrategies();

    @Override
    default boolean accept(MagicContext context) {
        return MagicAdapter.super.accept(context)
                && accept(new DelegateWrapper(supportStrategies(),context.getExceptionStrategy()));

    }
}
