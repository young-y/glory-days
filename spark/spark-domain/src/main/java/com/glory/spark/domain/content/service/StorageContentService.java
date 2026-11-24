/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.spark.domain.content.service;

import com.glory.spark.domain.content.bo.SparkContentBo;

import java.util.List;

/**
 * @author YY
 * @date 2026/11/17
 * @description: TODO
 */
public interface StorageContentService {

    SparkContentBo storage(SparkContentBo content);

    default List<SparkContentBo> storage(List<SparkContentBo> contentList){
        return contentList.stream().map(this::storage).toList();
    }
}
