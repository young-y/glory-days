/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.spark.app.example.domain;

import com.glory.foundation.basic.domain.GloryResponse;

/**
 * @author YY
 * @date 2026/11/17
 * @description: TODO
 */
public class SparkResponse<E> extends GloryResponse<E> {
    public static <T> SparkResponse<T> Success() {
        return new SparkResponse<>();
    }
}
