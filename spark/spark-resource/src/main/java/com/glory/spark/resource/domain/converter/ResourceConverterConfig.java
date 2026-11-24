/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.spark.resource.domain.converter;


import com.glory.foundation.basic.context.ScopedContext;
import com.glory.foundation.data.model.domain.converter.DomainConverter;
import com.glory.foundation.data.model.domain.converter.DomainFactory;
import com.glory.spark.domain.core.bo.SparkCodeBo;
import com.glory.spark.domain.core.bo.SparkTypeBo;
import com.glory.spark.domain.core.bo.TaskCodeBo;
import com.glory.spark.resource.domain.entity.SparkCodeEntity;
import com.glory.spark.resource.domain.entity.SparkTypeEntity;
import com.glory.spark.resource.domain.entity.TaskCodeEntity;
import org.springframework.beans.BeanUtils;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.Optional;

/**
 * @author : YY
 * @date : 2026/1/9
 * @descprition :
 *
 */
@Configuration
public class ResourceConverterConfig {

	@Bean
	public DomainConverter<SparkCodeEntity, SparkCodeBo> codeDefinitionEntityToBo(){
		return new DomainConverter<SparkCodeEntity, SparkCodeBo>() {
			@Override
			public SparkCodeBo convert(SparkCodeEntity entity) {
				SparkCodeBo bo = new SparkCodeBo();
				BeanUtils.copyProperties(entity,bo,entity.getIgnorePropertiesInSync().toArray(String[]::new));
				Optional.ofNullable(entity.getTasks()).ifPresent(tasks -> {
					List<TaskCodeBo> bos = tasks.stream()
							.map(task -> DomainFactory.convert(task, TaskCodeBo.class)).toList();
					bo.setTasks(bos);
				});
				Optional.ofNullable(entity.getSparkType())
						.ifPresent(sparkType -> bo.setSparkType(DomainFactory.convert(sparkType, SparkTypeBo.class)));
				return bo;
			}
		};
	}

	@Bean
	public DomainConverter<SparkCodeBo, SparkCodeEntity> codeDefinitionBoToEntity(){
		return new DomainConverter<SparkCodeBo, SparkCodeEntity>() {
			@Override
			public SparkCodeEntity convert(SparkCodeBo bo) {
				SparkCodeEntity entity = new SparkCodeEntity();
				BeanUtils.copyProperties(bo,entity,bo.getIgnorePropertiesInSync().toArray(String[]::new));
				if (null ==bo.getListId()){//sparkCode can't update
					entity.setCode(bo.getCode());
				}
				Optional.ofNullable(bo.getTasks()).ifPresent(tasks -> {
					List<TaskCodeEntity> entities = tasks.stream()
							.map(task -> DomainFactory.convert(task, TaskCodeEntity.class)).toList();
					entity.setTasks(entities);
				});
				Optional.ofNullable(bo.getSparkType())
						.ifPresent(sparkType -> entity.setSparkType(DomainFactory.convert(sparkType,SparkTypeEntity.class)));
				if (!StringUtils.hasLength(entity.getTenant())){
					entity.setTenant(ScopedContext.getTenantCode());
				}
				return entity;
			}
		};
	}

	@Bean
	public DomainConverter<TaskCodeEntity, TaskCodeBo> taskCodeDefinitionEntityToBo(){
		return new DomainConverter<TaskCodeEntity, TaskCodeBo>() {
			@Override
			public TaskCodeBo convert(TaskCodeEntity entity) {
				TaskCodeBo bo = new TaskCodeBo();
				BeanUtils.copyProperties(entity,bo,entity.getIgnorePropertiesInSync().toArray(String[]::new));
				Optional.ofNullable(entity.getSparkCode())
						.ifPresent(sparkCode -> bo.setSparkCode(DomainFactory.convert(sparkCode,SparkCodeBo.class)));
				return bo;
			}
		};
	}

	@Bean
	public DomainConverter<TaskCodeBo, TaskCodeEntity> taskCodeDefinitionBoToEntity(){
		return new DomainConverter<TaskCodeBo, TaskCodeEntity>() {
			@Override
			public TaskCodeEntity convert(TaskCodeBo bo) {
				TaskCodeEntity entity = new TaskCodeEntity();
				BeanUtils.copyProperties(bo,entity,bo.getIgnorePropertiesInSync().toArray(String[]::new));
				if (null == bo.getListId()){//taskCode can't update
					entity.setCode(bo.getCode());
				}
//				Optional.ofNullable(bo.getSparkCode())
//						.ifPresent(sparkCode -> entity.setSparkCode(DomainFactory.convert(sparkCode,SparkCodeEntity.class)));
				if (!StringUtils.hasLength(entity.getTenant())){
					entity.setTenant(ScopedContext.getTenantCode());
				}
				return entity;
			}
		};
	}

	@Bean
	public DomainConverter<SparkTypeEntity, SparkTypeBo> typeDefinitionEntityToBo(){
		return new DomainConverter<SparkTypeEntity, SparkTypeBo>() {
			@Override
			public SparkTypeBo convert(SparkTypeEntity entity) {
				SparkTypeBo bo = new SparkTypeBo();
				BeanUtils.copyProperties(entity,bo,entity.getIgnorePropertiesInSync().toArray(String[]::new));
				return bo;
			}
		};
	}

	@Bean
	public DomainConverter<SparkTypeBo, SparkTypeEntity> typeDefinitionBoToEntity(){
		return new DomainConverter<SparkTypeBo, SparkTypeEntity>() {
			@Override
			public SparkTypeEntity convert(SparkTypeBo bo) {
				SparkTypeEntity entity = new SparkTypeEntity();
				BeanUtils.copyProperties(bo,entity,bo.getIgnorePropertiesInSync().toArray(String[]::new));
				if (bo.getListId() == null){//sparkType can't update
					entity.setType(bo.getType());
				}
				if (!StringUtils.hasLength(entity.getTenant())){
					entity.setTenant(ScopedContext.getTenantCode());
				}
				return entity;
			}
		};
	}
//
//	@Bean
//	public DomainConverter<SparkRelationEntity, SparkRelationBo> relationEntityToBo(){
//		 return new DomainConverter<SparkRelationEntity, SparkRelationBo>() {
//			@Override
//			public SparkRelationBo convert(SparkRelationEntity entity) {
//				SparkRelationBo bo = new SparkRelationBo();
//				BeanUtils.copyProperties(entity,bo);
//				return bo;
//			}
//		};
//	}
//
//	@Bean
//	public DomainConverter<SparkRelationBo, SparkRelationEntity> relationBoToEntity(){
//		 return new DomainConverter<SparkRelationBo, SparkRelationEntity>() {
//			 @Override
//			 public SparkRelationEntity convert(SparkRelationBo bo) {
//				 SparkRelationEntity entity = new SparkRelationEntity();
//				 BeanUtils.copyProperties(bo,entity);
//				 if (!StringUtils.hasLength(entity.getTenant())){
//					 entity.setTenant(AppContext.getTenantCode());
//				 }
//				 return entity;
//			 }
//		 };
//	}
//
//	@Bean
//	public DomainConverter<SparkTaskRelationEntity, SparkTaskRelationBo> taskRelationEntityToBo(){
//		 return new DomainConverter<SparkTaskRelationEntity, SparkTaskRelationBo>() {
//			 @Override
//			 public SparkTaskRelationBo convert(SparkTaskRelationEntity entity) {
//				 SparkTaskRelationBo bo = new SparkTaskRelationBo();
//				 BeanUtils.copyProperties(entity,bo);
//				 return bo;
//			 }
//		 };
//	}
//
//	@Bean
//	 public DomainConverter<SparkTaskRelationBo, SparkTaskRelationEntity> taskRelationBoToEntity(){
//		 return new DomainConverter<SparkTaskRelationBo, SparkTaskRelationEntity>() {
//			 @Override
//			 public SparkTaskRelationEntity convert(SparkTaskRelationBo bo) {
//				 SparkTaskRelationEntity entity = new SparkTaskRelationEntity();
//				 BeanUtils.copyProperties(bo,entity);
//				 if (!StringUtils.hasLength(entity.getTenant())){
//					 entity.setTenant(AppContext.getTenantCode());
//				 }
//				 return entity;
//			 }
// 		};
//	}

}
