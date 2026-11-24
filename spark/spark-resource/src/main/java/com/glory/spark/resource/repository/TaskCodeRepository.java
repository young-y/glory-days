/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.spark.resource.repository;


import com.glory.spark.resource.domain.entity.TaskCodeEntity;
import jakarta.annotation.Nonnull;
import org.jspecify.annotations.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * @author : YY
 * @date : 2026/1/12
 * @descprition :
 *
 */
@Repository
public interface TaskCodeRepository extends JpaRepository<TaskCodeEntity, Long>, JpaSpecificationExecutor<TaskCodeEntity> {
    List<TaskCodeEntity> findByCodeId(Long codeId);
    @Query("select  t from TaskCodeEntity t where t.codeId  in (select c.listId from SparkCodeEntity c where c.typeId =:typeId )")
    List<TaskCodeEntity> findByTypeId(@Param("typeId") Long typeId);

    List<TaskCodeEntity> findByCodeAndTenant(@Nonnull String code, String tenant);
    void deleteByCodeId(Long codeId);
//    void deleteByTypeId(Long typeId);

//    TaskCodeEntity findByCodeAndTypeIdAndTenant(@NonNull String code, @NonNull Long typeId, @NonNull String tenant);
}
