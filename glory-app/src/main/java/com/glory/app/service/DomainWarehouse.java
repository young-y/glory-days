/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.app.service;

import jakarta.annotation.Nonnull;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Supplier;

/**
 * @author YY
 * @date 2026/11/20
 * @description: TODO
 */
public interface DomainWarehouse<T> {

    void register(T domain);
    default void registers(List<T> domains){
        Optional.ofNullable(domains).ifPresent(ds->ds.forEach(this::register));
    }

    List<T> findAll();

    default T find(Function<List<T>,T> supplier){
        return supplier.apply(findAll());
    }
    default List<T> finds(Function<List<T>,List<T>> supplier){
        return supplier.apply(findAll());
    }
}
