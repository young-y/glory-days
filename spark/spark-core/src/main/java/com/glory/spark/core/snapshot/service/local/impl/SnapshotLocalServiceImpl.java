/*
 * Copyright (c) 2025. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.spark.core.snapshot.service.local.impl;


import com.glory.foundation.basic.context.ScopedContext;
import com.glory.foundation.data.model.domain.converter.DomainFactory;
import com.glory.spark.core.snapshot.domain.bo.SnapshotBo;
import com.glory.spark.core.snapshot.domain.bo.SnapshotDetailBo;
import com.glory.spark.core.snapshot.domain.entity.SnapshotDetailEntity;
import com.glory.spark.core.snapshot.domain.entity.SnapshotEntity;
import com.glory.spark.core.snapshot.domain.rest.SnapshotRequest;
import com.glory.spark.core.snapshot.domain.rest.SnapshotResponse;
import com.glory.spark.core.snapshot.repository.SnapshotDetailRepository;
import com.glory.spark.core.snapshot.repository.SnapshotRepository;
import com.glory.spark.core.snapshot.service.local.SnapshotLocalService;
import jakarta.annotation.Nonnull;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import jakarta.persistence.criteria.Subquery;
import org.jspecify.annotations.NonNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;

/**
 * @author : YY
 * @date : 2025/11/18
 * @descprition :
 *
 */
@Service
public class SnapshotLocalServiceImpl implements SnapshotLocalService {
	private final Logger logger = LoggerFactory.getLogger(getClass());
	@Autowired
	private SnapshotRepository snapshotRepository;
	@Autowired
	private SnapshotDetailRepository detailRepository;
	@PersistenceContext
	private EntityManager entityManager;
//	@Resource(name = "mvcConversionService")
//	private ConversionService mvcConversionService;

	/**
     * @param snapshotId
     * @return
     */
	@Override
	public SnapshotBo findById(@Nonnull Long snapshotId) {
		SnapshotEntity entity = snapshotRepository.findById(snapshotId).orElse(null);
		if (null == entity) {
			return null;
		}
		return DomainFactory.convert(fullSnapshot( entity, false),SnapshotBo.class);
	}

	/**
	 * @param bo
	 * @return
	 */
	@Override
	public SnapshotBo saveAndUpdate(@Nonnull SnapshotBo bo) {
		SnapshotEntity entity = DomainFactory.convert(bo,SnapshotEntity.class);
		SnapshotEntity snapshotEntity = snapshotRepository.saveAndFlush(entity);
		if (bo.isSaveDetails()){//due to async reasons, Details are not saved in the process.
			Optional.ofNullable(entity.getDetails()).ifPresent(ds -> {
				ds.forEach(d -> {
					d.setSnapshotId(snapshotEntity.getSnapshotId());
				});
				List<SnapshotDetailEntity> entities = detailRepository.saveAllAndFlush(ds);
				snapshotEntity.setDetails(entities);
			});
		}
		return DomainFactory.convert(snapshotEntity,SnapshotBo.class);
	}

	/**
	 * @param request
	 * @return
	 */
	@Override
	public SnapshotResponse<SnapshotBo> querySnapshots(@Nonnull SnapshotRequest request) {
		SnapshotResponse<SnapshotBo> response = new SnapshotResponse<>();
		Specification<SnapshotEntity> spec = (root, query, cb)-> {
				List<Predicate> conditions = new ArrayList<>();
				Optional.ofNullable(request.getSnapshotId()).ifPresent(s -> conditions.add(cb.equal(root.get("snapshotId"), s)));
				Optional.ofNullable(request.getAppName()).ifPresent(s -> conditions.add(cb.equal(root.get("appName"), s)));
				Optional.ofNullable(request.getSerialId()).ifPresent(s -> conditions.add(cb.equal(root.get("serialId"), s)));
				Optional.ofNullable(request.getSparkCode()).ifPresent(s -> conditions.add(cb.like(root.get("sparkCode"), s + "%")));
				Optional.ofNullable(request.getSource()).ifPresent(s -> conditions.add(cb.equal(root.get("source"), s)));
				Optional.ofNullable(request.getTenant()).ifPresent(s -> conditions.add(cb.equal(root.get("tenant"), s)));
				if (CollectionUtils.isEmpty(request.getStatuses())) {
					Optional.ofNullable(request.getStatus()).ifPresent(s -> conditions.add(cb.equal(root.get("status"), s)));
				} else {
					CriteriaBuilder.In<Object> status = cb.in(root.get("status"));
					request.getStatuses().forEach(status::value);
					conditions.add(status);
				}
				Optional.ofNullable(request.getStartTime()).ifPresent(s -> conditions.add(cb.greaterThanOrEqualTo(root.get("processDate"), s)));
				Optional.ofNullable(request.getEndTime()).ifPresent(s -> conditions.add(cb.lessThan(root.get("processDate"), s)));
				return query.where(conditions.toArray(Predicate[]::new)).getRestriction();
		};
		if (null != request.getPage()) {
			Page<SnapshotEntity> entityPage = snapshotRepository.findAll(spec, request.createPageRequest());
			response.initPage(request.getPage());
			response.getPage().setTotalElements(entityPage.getTotalElements());
			response.getPage().setTotalPages(entityPage.getTotalPages());
			response.getPage().setNext(entityPage.hasNext());
			response.setElements(entityPage.getContent().stream().map(e-> DomainFactory.convert(fullSnapshot( e, request.isFull()),SnapshotBo.class)).toList());
		} else {
			List<SnapshotEntity> entities = snapshotRepository.findAll(spec);
			response.setElements(entities.stream().map(e-> DomainFactory.convert(fullSnapshot( e, request.isFull()),SnapshotBo.class)).toList());
		}
		return response;
	}

	private SnapshotEntity fullSnapshot(SnapshotEntity snapshot,boolean full) {
		if(full){
			List<SnapshotDetailEntity> detailEntities = detailRepository.findBySnapshotId(snapshot.getSnapshotId());
			snapshot.setDetails(detailEntities);
		}
		return snapshot;
	}

	/**
	 * @param detailId
	 * @return
	 */
	@Override
	public SnapshotDetailBo findByDetailId(@Nonnull Long detailId) {
		SnapshotDetailEntity entity = detailRepository.findById(detailId).orElse(null);
		if (null != entity) {
			return DomainFactory.convert(fullDetail(entity, false),SnapshotDetailBo.class);
		}
		return null;
	}

	/**
	 * @param snapshotId
	 * @return
	 */
	@Override
	public SnapshotResponse<SnapshotDetailBo> findBySnapshotId(@Nonnull Long snapshotId) {
		SnapshotResponse<SnapshotDetailBo> response = new SnapshotResponse<>();
		detailRepository.findBySnapshotId(snapshotId).forEach(d -> {
			response.addElement(DomainFactory.convert(d,SnapshotDetailBo.class));
		});
		return response;
	}

	/**
	 * @param taskCode
	 * @return
	 */
	@Override
	public SnapshotResponse<SnapshotDetailBo> findByTaskCode(@Nonnull String taskCode) {
		SnapshotResponse<SnapshotDetailBo> response = new SnapshotResponse<>();
		detailRepository.findByTaskCodeAndTenant(taskCode, ScopedContext.getTenantCode()).forEach(d -> {
			response.addElement(DomainFactory.convert(d,SnapshotDetailBo.class));
		});
		return response;
	}

	/**
	 * @param detailBo
	 * @return
	 */
	@Override
	public SnapshotDetailBo saveAndUpdate(@Nonnull SnapshotDetailBo detailBo) {
		SnapshotDetailEntity entity = DomainFactory.convert(detailBo,SnapshotDetailEntity.class);
		SnapshotDetailEntity detailEntity = detailRepository.saveAndFlush(entity);
		return DomainFactory.convert(detailEntity,SnapshotDetailBo.class);
	}


	@Override
	public SnapshotResponse<SnapshotDetailBo> queryDetails(@NonNull SnapshotRequest request) {
		SnapshotResponse<SnapshotDetailBo> response = new SnapshotResponse<>();
		Specification<SnapshotDetailEntity> spec = (root, query, cb) -> {
			List<Predicate> predicates = new LinkedList<>();
			if (request.hasSnapshotCondition()) {
				List<Predicate> snapshotConditions = new LinkedList<>();
				Subquery<Long> snapshotQuery = query.subquery(Long.class);
				Root<SnapshotEntity> snapshotRoot = snapshotQuery.from(SnapshotEntity.class);
				Optional.ofNullable(request.getAppName()).ifPresent(s -> snapshotConditions.add(cb.equal(snapshotRoot.get("appName"), s)));
				Optional.ofNullable(request.getSparkCode()).ifPresent(s -> snapshotConditions.add(cb.equal(snapshotRoot.get("sparkCode"), s)));
				Optional.ofNullable(request.getStartTime()).ifPresent(s -> snapshotConditions.add(cb.lessThan(snapshotRoot.get("processDate"), s)));
				Optional.ofNullable(request.getEndTime()).ifPresent(s -> snapshotConditions.add(cb.greaterThanOrEqualTo(snapshotRoot.get("processDate"), s)));
				snapshotQuery.select(snapshotRoot.get("snapshotId")).where( snapshotConditions);
				predicates.add(cb.in(root.get("snapshotId")).value(snapshotQuery));
			}
			Optional.ofNullable(request.getTaskCode()).ifPresent(s -> predicates.add(cb.equal(root.get("taskCode"), s)));
			Optional.ofNullable(request.getType()).ifPresent(s -> predicates.add(cb.equal(root.get("type"), s)));
			Optional.ofNullable(request.getSource()).ifPresent(s -> predicates.add(cb.equal(root.get("source"), s)));
			Optional.ofNullable(request.getStatuses()).ifPresent(s -> predicates.add(root.get("status").in(s)));
			if (CollectionUtils.isEmpty(request.getStatuses())){
				Optional.ofNullable(request.getStatus()).ifPresent(s -> predicates.add(cb.equal(root.get("status"), s)));
			}
			Optional.ofNullable(request.getSnapshotId()).ifPresent(s -> predicates.add(cb.equal(root.get("snapshotId"), s)));
			Optional.ofNullable(request.getDetailId()).ifPresent(s -> predicates.add(cb.equal(root.get("detailId"), s)));
			Optional.ofNullable(request.getStrategy()).ifPresent(s -> predicates.add(cb.equal(root.get("strategy"), s)));
			return query.where(predicates.toArray(Predicate[]::new)).getRestriction();
		};
		if (request.getPage()!= null){
			Page<SnapshotDetailEntity> page = detailRepository.findAll(spec, request.createPageRequest());
			response.initPage(request.getPage());
			response.getPage().setTotalElements(page.getTotalElements());
			response.getPage().setTotalPages(page.getTotalPages());
			response.getPage().setNext(page.hasNext());
			response.setElements(page.map(entity -> DomainFactory.convert(fullDetail( entity, request.isFull()), SnapshotDetailBo.class)).toList());
		}else {
			List<SnapshotDetailEntity> list = detailRepository.findAll(spec);
			response.setElements(list.stream().map(entity -> DomainFactory.convert(fullDetail(entity, request.isFull()), SnapshotDetailBo.class)).toList());
		}
		return response;
	}

	private SnapshotDetailEntity fullDetail(SnapshotDetailEntity detail,boolean full) {
		if(full){
			snapshotRepository.findById(detail.getSnapshotId()).ifPresent(detail::setSnapshot);
		}
		return detail;
	}

}
