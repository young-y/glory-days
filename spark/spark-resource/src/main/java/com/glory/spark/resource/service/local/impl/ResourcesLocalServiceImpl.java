/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.spark.resource.service.local.impl;


import com.glory.foundation.basic.context.ScopedContext;
import com.glory.foundation.basic.domain.BooleanEnum;
import com.glory.foundation.data.model.domain.converter.DomainFactory;
import com.glory.spark.domain.core.bo.SparkCodeBo;
import com.glory.spark.domain.core.bo.SparkTypeBo;
import com.glory.spark.domain.core.bo.TaskCodeBo;
import com.glory.spark.resource.domain.bo.ResourceRequest;
import com.glory.spark.resource.domain.bo.ResourceResponse;
import com.glory.spark.resource.domain.entity.SparkCodeEntity;
import com.glory.spark.resource.domain.entity.SparkTypeEntity;
import com.glory.spark.resource.domain.entity.TaskCodeEntity;
import com.glory.spark.resource.repository.SparkCodeRepository;
import com.glory.spark.resource.repository.SparkTypeRepository;
import com.glory.spark.resource.repository.TaskCodeRepository;
import com.glory.spark.resource.service.local.ResourcesLocalService;
import jakarta.annotation.Nonnull;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import jakarta.persistence.criteria.Subquery;
import org.jspecify.annotations.NonNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;

/**
 * @author : YY
 * @date : 2026/1/12
 * @descprition :
 *
 */
@Service
public class ResourcesLocalServiceImpl implements ResourcesLocalService {
	private final Logger logger = LoggerFactory.getLogger(ResourcesLocalServiceImpl.class);
	private SparkCodeRepository sparkCodeRepository;
	private SparkTypeRepository sparkTypeRepository;
	private TaskCodeRepository taskCodeRepository;
	@PersistenceContext
	private EntityManager entityManager;

	@Override
	@Transactional
	@CachePut(cacheNames = "sparkCode", key = "#p0.listId",condition = "#p0.listId !=null")
	public SparkCodeBo saveSparkCode(@NonNull SparkCodeBo sparkCodeBo) {
		SparkCodeEntity entity = DomainFactory.convert(sparkCodeBo, SparkCodeEntity.class);
		if (entity.getSparkType() != null){
			SparkTypeEntity typeEntity = updateSparkType(entity.getSparkType());
			entity.setSparkType(typeEntity);
			entity.setTypeId(typeEntity.getListId());
		}
		SparkCodeEntity codeEntity = sparkCodeRepository.saveAndFlush(entity);
		Optional.ofNullable(entity.getTasks()).ifPresent(tasks -> {
			tasks.forEach(task -> {
				task.setCodeId(codeEntity.getListId());
			});
			taskCodeRepository.saveAllAndFlush(tasks);
		});
		//Avoid the problem of inconsistent reading and writing caused by caching.
		entityManager.flush();
		entityManager.clear();
		return findSparkCode(codeEntity.getListId());
	}

	@Override
	@Cacheable(cacheNames = "sparkCode", key = "#p0",unless = "#result ==null")
	public SparkCodeBo findSparkCode(@NonNull Long listId) {
		SparkCodeEntity entity = sparkCodeRepository.findById(listId).orElse( null);
		if (entity == null) {
			return null;
		}
		return DomainFactory.convert(fullSparkCode(entity,true), SparkCodeBo.class);
	}

	@Override
	@Cacheable(cacheNames = "sparkCode", key = "#p0+'-'+#p1",unless = "#result ==null")
	public SparkCodeBo findSparkCode(@NonNull String code, @Nonnull String type) {
		ResourceRequest request = new ResourceRequest();
		request.setSparkCode(code);
		request.setType(type);
		request.setTenant(ScopedContext.getTenantCode());
		request.setFull(true);
		ResourceResponse<SparkCodeBo> response = querySparkCodes(request);
		return response.getElement();
	}

	@Override
	@Cacheable(cacheNames = "sparkCode", key = "#p0",unless = "#result ==null || #result.size() ==0")
	public List<SparkCodeBo> findSparkCodesByType(@NonNull Long typeId) {
		List<SparkCodeEntity> entities = sparkCodeRepository.findByTypeId(typeId);
		if (!CollectionUtils.isEmpty(entities)){
			return entities.stream().map(entity -> {
                return DomainFactory.convert(fullSparkCode(entity,true),SparkCodeBo.class);
            }).toList();
		}
		return List.of();
	}

	@Override
	public List<SparkCodeBo> findSparkCodesByCode(@NonNull String code) {
		List<SparkCodeEntity> entities = sparkCodeRepository.findSparkCodes(code, ScopedContext.getTenantCode());
		if (!CollectionUtils.isEmpty(entities)){
			return entities.stream().map(entity -> {
                return DomainFactory.convert(fullSparkCode(entity,true),SparkCodeBo.class);
            }).toList();
		}
		return List.of();
	}

	@Override
	public ResourceResponse<SparkCodeBo> querySparkCodes(@NonNull ResourceRequest request) {
		ResourceResponse<SparkCodeBo> response = new ResourceResponse<>();
		Specification<SparkCodeEntity> spec = (root, query, cb)->{
			List<Predicate> predicates = new LinkedList<>();
			Optional.ofNullable(request.getTenant()).ifPresent(tenant -> {
				predicates.add(cb.equal(root.get("tenant"), tenant));
			});
			Optional.ofNullable(request.getType()).ifPresent(type -> {
				Subquery<Long> subquery = query.subquery(Long.class);
				Root<SparkTypeEntity> sparkTypeRoot = subquery.from(SparkTypeEntity.class);
				List<Predicate> subPredicates = new LinkedList<>();
				subPredicates.add(cb.equal(sparkTypeRoot.get("type"), type));
				Optional.ofNullable(request.getTenant()).ifPresent(tenant -> {
					subPredicates.add(cb.equal(sparkTypeRoot.get("tenant"), tenant));
				});
				Optional.ofNullable(request.getStatus()).ifPresent(status -> {
					subPredicates.add(cb.equal(sparkTypeRoot.get("status"), status));
				});
				subquery.select(sparkTypeRoot.get("listId")).where(subPredicates);
				predicates.add(cb.in(root.get("typeId")).value(subquery));
			});
			Optional.ofNullable(request.getStatus()).ifPresent(status -> {
				predicates.add(cb.equal(root.get("status"), status));
			});
			Optional.ofNullable(request.getSparkCode()).ifPresent(code -> {
				predicates.add(cb.equal(root.get("code"), code));
			});
			Optional.ofNullable(request.getName()).ifPresent(name -> {
				predicates.add(cb.like(root.get("name"), "%" + name + "%"));
			});
			return query.where(predicates.toArray(Predicate[]::new)).getRestriction();
		};
		if (request.getPage() != null){
			Page<SparkCodeEntity> page = sparkCodeRepository.findAll(spec, request.createPageRequest());
			response.initPage(request.getPage());
			response.setElements(page.stream().map(entity -> {
				return DomainFactory.convert(fullSparkCode(entity,request.isFull()),SparkCodeBo.class);
			}).toList());
			response.getPage().setTotalPages(page.getTotalPages());
			response.getPage().setNext(page.hasNext());
			response.getPage().setTotalElements(page.getTotalElements());
		}else {
			List<SparkCodeEntity> entities = sparkCodeRepository.findAll(spec);
			response.setElements(entities.stream()
					.map(entity -> {
						return DomainFactory.convert(fullSparkCode(entity,request.isFull()),SparkCodeBo.class);
					}).toList());
		}
		return response;
	}

	private SparkCodeEntity fullSparkCode(SparkCodeEntity sparkCode,boolean full) {
		if ( full){
			sparkTypeRepository.findById(sparkCode.getTypeId()).ifPresent(sparkCode::setSparkType);
			sparkCode.setTasks(taskCodeRepository.findByCodeId(sparkCode.getListId()));
		}
		return sparkCode;
	}

	@Override
	@Transactional
	@Caching( evict = {@CacheEvict(value = "sparkCode",key = "#p0")
			,@CacheEvict(value = "taskCode",allEntries = true)})
	public ResourceResponse<SparkCodeBo> deleteSparkCode(@NonNull Long listId, boolean physics) {
		if ( physics){
			taskCodeRepository.deleteByCodeId(listId);
			sparkCodeRepository.deleteById(listId);
		}else {
			List<TaskCodeEntity> taskCodes = taskCodeRepository.findByCodeId(listId);
			Optional.ofNullable(taskCodes).ifPresent(tasks -> {
				tasks.forEach(task -> {
					task.setStatus(BooleanEnum.False);
				});
				taskCodeRepository.saveAllAndFlush(tasks);
			});
			sparkCodeRepository.findById(listId).ifPresent(entity -> {
				entity.setStatus(BooleanEnum.False);
				sparkCodeRepository.saveAndFlush(entity);
			});
		}
		return ResourceResponse.Success();
	}

	@Override
	@Transactional
	@CachePut(cacheNames = "sparkType", key = "#p0.listId",condition = "#p0.listId !=null")
	public SparkTypeBo saveSparkType(@NonNull SparkTypeBo sparkTypeBo) {
		SparkTypeEntity entity = DomainFactory.convert(sparkTypeBo, SparkTypeEntity.class);
		SparkTypeEntity newEntity = sparkTypeRepository.saveAndFlush(entity);
		//Avoid the problem of inconsistent reading and writing caused by caching.
		entityManager.flush();
		entityManager.detach(newEntity);
		return findSparkType(newEntity.getListId());
	}

	@Override
	@Cacheable(cacheNames = "sparkType", key = "#p0",unless = "#result ==null")
	public SparkTypeBo findSparkType(@NonNull Long listId) {
		SparkTypeEntity entity = sparkTypeRepository.findById(listId).orElse( null);
//		Assert.notNull(entity, "SparkType["+listId+"] can't found..");
		if (entity == null){
			return null;
		}
		return DomainFactory.convert(entity, SparkTypeBo.class);
	}

	@Override
	@Cacheable(cacheNames = "sparkType", key = "#p0",unless = "#result ==null")
	public SparkTypeBo findSparkType(@NonNull String type) {
		SparkTypeEntity entity = sparkTypeRepository.findByTypeAndTenant(type, ScopedContext.getTenantCode());
//		Assert.notNull(entity, "SparkTypeEntity["+type+"-"+tenant+"] can't be null.");
		if (entity != null){
			return DomainFactory.convert(entity, SparkTypeBo.class);
		}
		return null;
	}

	@Override
	public ResourceResponse<SparkTypeBo> querySparkTypes(@NonNull ResourceRequest request) {
		ResourceResponse<SparkTypeBo> response = new ResourceResponse<>();
		Specification<SparkTypeEntity> spec = (root, query, cb)->{
			List<Predicate> predicates = new LinkedList<>();
			Optional.ofNullable(request.getStatus()).ifPresent(status ->
				predicates.add(cb.equal(root.get("status"), status))
			);
			Optional.ofNullable(request.getType()).ifPresent(type ->
				predicates.add(cb.equal(root.get("type"), request.getType()))
			);
			Optional.ofNullable(request.getName()).ifPresent(name -> {
				predicates.add(cb.like(root.get("name"), "%" + name + "%"));
			});
			Optional.ofNullable(request.getTenant()).ifPresent(tenant ->predicates.add(cb.equal(root.get("tenant"), tenant)));
            return query.where(predicates.toArray(Predicate[]::new)).getRestriction();
        };
		if (request.getPage() != null){
			Page<SparkTypeEntity> page = sparkTypeRepository.findAll(spec, request.createPageRequest());
			response.initPage(request.getPage());
			response.setElements(page.map(entity -> DomainFactory.convert(entity, SparkTypeBo.class)).toList());
			response.getPage().setTotalPages(page.getTotalPages());
			response.getPage().setTotalElements(page.getTotalElements());
			response.getPage().setNext(page.hasNext());
			return response;
		}else {
			List<SparkTypeEntity> types = sparkTypeRepository.findAll(spec);
			response.setElements(types.stream().map(entity -> DomainFactory.convert(entity, SparkTypeBo.class)).toList());
		}
		return response;
	}

	@Override
	@Transactional
	@Caching( evict = {@CacheEvict(value = "sparkType",key = "#p0")
			,@CacheEvict(value = "sparkCode",allEntries = true)
			,@CacheEvict(value = "taskCode",allEntries = true)})
	public ResourceResponse<SparkTypeBo> deleteSparkType(@NonNull Long listId, boolean physics) {
		if ( physics){
			taskCodeRepository.findByTypeId(listId).forEach(task -> {
				taskCodeRepository.delete(task);
			});
			sparkCodeRepository.deleteByTypeId(listId);
			sparkTypeRepository.deleteById(listId);
		}else {
			sparkCodeRepository.findByTypeId(listId).forEach(code -> {
				code.setStatus(BooleanEnum.False);
				sparkCodeRepository.saveAndFlush(code);
			});
			taskCodeRepository.findByTypeId(listId).forEach(task -> {
				task.setStatus(BooleanEnum.False);
				taskCodeRepository.saveAndFlush(task);
			});
			sparkTypeRepository.findById(listId).ifPresent(entity -> {
				entity.setStatus(BooleanEnum.False);
				sparkTypeRepository.saveAndFlush(entity);
			});
		}
		return ResourceResponse.Success();
	}

	@Override
	@Transactional
	@CachePut(cacheNames = "taskCode", key = "#p0.listId",condition = "#p0.listId !=null")
	public TaskCodeBo saveTaskCode(@NonNull TaskCodeBo taskCodeBo) {
		TaskCodeEntity entity = DomainFactory.convert(taskCodeBo, TaskCodeEntity.class);
		TaskCodeEntity newEntity = taskCodeRepository.saveAndFlush(entity);
		//Avoid the problem of inconsistent reading and writing caused by caching.
		entityManager.flush();
		entityManager.detach(newEntity);
		return findTaskCode(newEntity.getListId());
	}

	@Override
	@Cacheable(cacheNames = "taskCode", key = "#p0",unless = "#result ==null")
	public TaskCodeBo findTaskCode(@NonNull Long listId) {
		TaskCodeEntity entity = taskCodeRepository.findById(listId).orElse( null);
//		Assert.notNull(entity, "TaskCode["+listId+"] not found");
		if (entity == null){
			return null;
		}
		return DomainFactory.convert(fullTaskCode(entity,true), TaskCodeBo.class);
	}

	@Override
	@Cacheable(cacheNames = "taskCode", key = "#p0",unless = "#result ==null || #result.size() ==0")
	public List<TaskCodeBo> findTaskCodeByCode(@NonNull Long codeId) {
		List<TaskCodeEntity> taskCodes = taskCodeRepository.findByCodeId(codeId);
		if (!CollectionUtils.isEmpty(taskCodes)){
			return taskCodes.stream()
					.map(entity ->DomainFactory.convert(fullTaskCode( entity,true), TaskCodeBo.class)).toList();
		}
		return List.of();
	}

	@Override
	@Cacheable(cacheNames = "taskCode", key = "#p0",unless = "#result ==null || #result.size() ==0")
	public List<TaskCodeBo> findTaskCodeByType(@NonNull Long typeId) {
		List<TaskCodeEntity> taskCodes = taskCodeRepository.findByTypeId(typeId);
		if (!CollectionUtils.isEmpty(taskCodes)){
			return taskCodes.stream()
					.map(entity -> DomainFactory.convert(entity, TaskCodeBo.class)).toList();
		}
		return List.of();
	}

	@Override
	public List<TaskCodeBo> findTaskCodeByCode(@NonNull String code) {
		List<TaskCodeEntity> tasks = taskCodeRepository.findByCodeAndTenant(code, ScopedContext.getTenantCode());
		if (null != tasks ){
			return tasks.stream()
					.map(entity -> DomainFactory.convert(fullTaskCode(entity,true), TaskCodeBo.class)).toList();
		}
		return List.of();
	}

	@Override
	public ResourceResponse<TaskCodeBo> queryTaskCodes(@NonNull ResourceRequest request) {
		ResourceResponse<TaskCodeBo> response = new ResourceResponse<>();
		Specification<TaskCodeEntity> spec = (root, query, cb)->{
			List<Predicate> predicates = new LinkedList<>();
			Optional.ofNullable(request.getStatus()).ifPresent(status ->
				predicates.add(cb.equal(root.get("status"), status))
			);
			Optional.ofNullable(request.getSparkCode()).ifPresent(code ->{//add sparkCode relation query
				Subquery<Long> subquery = query.subquery(Long.class);
				Root<SparkCodeEntity> codeRoot = subquery.from(SparkCodeEntity.class);
				List<Predicate> codePredicates = new LinkedList<>();
				codePredicates.add(cb.equal(codeRoot.get("code"), code));
				Optional.ofNullable(request.getStatus()).ifPresent(status ->
						codePredicates.add(cb.equal(codeRoot.get("status"), status))
				);
				Optional.ofNullable(request.getTenant()).ifPresent(tenant ->codePredicates.add(cb.equal(codeRoot.get("tenant"), tenant)));
				subquery.select(codeRoot.get("listId")).where(codePredicates);
				predicates.add(cb.in(root.get("codeId")).value(subquery));
				}
			);
			Optional.ofNullable(request.getName()).ifPresent(name -> {
				predicates.add(cb.like(root.get("name"), "%" + name + "%"));
			});
			Optional.ofNullable(request.getTemplateCode()).ifPresent(template ->
				predicates.add(cb.equal(root.get("templateCode"), template))
			);
			Optional.ofNullable(request.getTaskCode()).ifPresent(code ->predicates.add(cb.equal(root.get("code"), code)));
			Optional.ofNullable(request.getTenant()).ifPresent(tenant ->predicates.add(cb.equal(root.get("tenant"), tenant)));
			return query.where(predicates.toArray(Predicate[]::new)).getRestriction();
		};
		if (request.getPage() != null){
			Page<TaskCodeEntity> page = taskCodeRepository.findAll(spec, request.createPageRequest());
			response.initPage(request.getPage());
			response.setElements(page.
					map(entity -> DomainFactory.convert(fullTaskCode(entity, request.isFull()), TaskCodeBo.class)).toList());
			response.getPage().setTotalPages(page.getTotalPages());
			response.getPage().setTotalElements(page.getTotalElements());
			response.getPage().setNext(page.hasNext());
		}else {
			List<TaskCodeEntity> taskCodes = taskCodeRepository.findAll(spec);
			response.setElements(taskCodes.stream().map(entity -> DomainFactory.convert(fullTaskCode(entity, request.isFull()), TaskCodeBo.class)).toList());
		}
		return response;
	}

	private TaskCodeEntity fullTaskCode(TaskCodeEntity taskCode,boolean full) {
		if ( full){
			sparkCodeRepository.findById(taskCode.getCodeId()).ifPresent(code -> {
				taskCode.setSparkCode(code);
				sparkTypeRepository.findById(code.getTypeId()).ifPresent(code::setSparkType);
			});
		}
		return taskCode;
	}

	private SparkTypeEntity updateSparkType(SparkTypeEntity sparkType) {
		if (sparkType.getListId() == null){
			SparkTypeEntity typeEntity = sparkTypeRepository.findByTypeAndTenant(sparkType.getType(), sparkType.getTenant());
			if (typeEntity == null){
				return sparkTypeRepository.saveAndFlush(sparkType);
			}
		}
		return sparkType;
	}

	/**
     * @param listId
     * @return
     */
	@Override
	@Transactional
	@Caching(evict = {@CacheEvict(value = "taskCode",key = "#p0")})
	public ResourceResponse<TaskCodeBo> deleteTaskCode(@NonNull Long listId, boolean physics) {
		if ( physics){
			taskCodeRepository.deleteById(listId);
		}else {
			taskCodeRepository.findById(listId).ifPresent(entity -> {
				entity.setStatus(BooleanEnum.False);
				taskCodeRepository.saveAndFlush(entity);
			});
		}
		return ResourceResponse.Success();
	}

	@Autowired
	public void setSparkCodeRepository(SparkCodeRepository sparkCodeRepository) {
		this.sparkCodeRepository = sparkCodeRepository;
	}

	@Autowired
	public void setSparkTypeRepository(SparkTypeRepository sparkTypeRepository) {
		this.sparkTypeRepository = sparkTypeRepository;
	}

	@Autowired
	public void setTaskCodeRepository(TaskCodeRepository taskCodeRepository) {
		this.taskCodeRepository = taskCodeRepository;
	}

}
