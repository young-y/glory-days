/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.spark.resource.domain.bo;

import com.glory.foundation.data.model.domain.page.PageResponse;

/**
 * @author YY
 * @date 2026/11/11
 * @description: TODO
 */
public class ResourceResponse<E> extends PageResponse<E> {

    public static <T> ResourceResponse<T> Success() {
        return new ResourceResponse<>();
    }
}
