/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.spark.resource.repository;


import com.glory.spark.resource.domain.entity.SparkCodeEntity;
import jakarta.annotation.Nonnull;
import org.jspecify.annotations.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

/**
 * @author : YY
 * @date : 2026/1/12
 * @descprition :
 *
 */
@Repository
public interface SparkCodeRepository extends JpaRepository<SparkCodeEntity,Long>, JpaSpecificationExecutor<SparkCodeEntity> {

    SparkCodeEntity findByCodeAndTypeIdAndTenant(@Nonnull String code,@Nonnull Long typeId , String tenant);

    @Query("select c from SparkCodeEntity c where c.code =:code and c.tenant =:tenant and c.typeId in (select t.listId from SparkTypeEntity t where t.type =:type) ")
    SparkCodeEntity findSparkCode(@Param("code") String code , @Param("type") String type ,@Param("tenant") String tenant);
    List<SparkCodeEntity> findByCodeAndTenant(@Nonnull String code , String tenant);
    void deleteByTypeId(@NonNull Long typeId);

    @Query("select c from SparkCodeEntity c where c.code =:code and c.tenant =:tenant")
    List<SparkCodeEntity> findSparkCodes(@NonNull @Param("code") String code  , @Param("tenant") String tenant);
    List<SparkCodeEntity> findByTypeId(@NonNull Long typeId);
}
