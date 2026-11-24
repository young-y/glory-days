/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.magic.snapshot.service.impl;

import com.glory.foundation.data.model.domain.converter.DomainFactory;
import com.glory.magic.domain.snapshot.MagicSnapshotBo;
import com.glory.magic.snapshot.domain.bo.MagicSnapshotRequest;
import com.glory.magic.snapshot.domain.bo.MagicSnapshotResponse;
import com.glory.magic.snapshot.domain.entity.MagicSnapshotEntity;
import com.glory.magic.snapshot.repository.MagicSnapshotRepository;
import com.glory.magic.snapshot.service.MagicSnapshotService;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.Predicate;
import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;

/**
 * @author YY
 * @date 2026/11/23
 * @description: TODO
 */
@Service
public class MagicSnapshotServiceImpl implements MagicSnapshotService {
    private MagicSnapshotRepository snapshotRepository;
    @Override
    public MagicSnapshotBo find(@NonNull Long listId) {
        MagicSnapshotEntity entity = snapshotRepository.findById(listId).orElse(null);
        if (entity != null){
            return DomainFactory.convert( entity, MagicSnapshotBo.class);
        }
        return null;
    }

    @Override
    public List<MagicSnapshotBo> findByPlanCode(@NonNull String planCode) {
        List<MagicSnapshotEntity> entities = snapshotRepository.findByPlanCode(planCode);
        if (entities != null && !entities.isEmpty()){
            return entities.stream().map(entity -> DomainFactory.convert( entity, MagicSnapshotBo.class)).toList();
        }
        return List.of();
    }

    @Override
    public List<MagicSnapshotBo> findByPlanId(@NonNull Long planId) {
        List<MagicSnapshotEntity> entities = snapshotRepository.findByPlanId(planId);
        if (entities != null && !entities.isEmpty()){
            return entities.stream().map(entity -> DomainFactory.convert( entity, MagicSnapshotBo.class)).toList();
        }
        return List.of();
    }

    @Override
    public MagicSnapshotBo save(@NonNull MagicSnapshotBo magicSnapshotBo) {
        MagicSnapshotEntity entity = DomainFactory.convert(magicSnapshotBo, MagicSnapshotEntity.class);
        entity = snapshotRepository.saveAndFlush(entity);
        return DomainFactory.convert(entity, MagicSnapshotBo.class);
    }

    @Override
    public MagicSnapshotResponse<MagicSnapshotBo> query(@NonNull MagicSnapshotRequest request) {
        MagicSnapshotResponse<MagicSnapshotBo> response = new MagicSnapshotResponse<>();
        Specification<MagicSnapshotEntity> specification = ((root, query, cb) ->{
            List<Predicate> predicates = new LinkedList<>();
            Optional.ofNullable(request.getPlanId()).ifPresent(s -> predicates.add(cb.equal(root.get("planId"), s)));
            Optional.ofNullable(request.getPlanCode()).ifPresent(s -> predicates.add(cb.equal(root.get("planCode"), s)));
            if (CollectionUtils.isEmpty(request.getStatuses())){
                Optional.ofNullable(request.getStatus()).ifPresent(s -> predicates.add(cb.equal(root.get("status"), s)));
            }else {
                CriteriaBuilder.In<Object> status = cb.in(root.get("status"));
                request.getStatuses().forEach(status::value);
                predicates.add(status);
            }
            Optional.ofNullable(request.getTenant()).ifPresent(s -> predicates.add(cb.equal(root.get("tenant"), s)));
            Optional.ofNullable(request.getTransmitStartTime()).ifPresent(s -> predicates.add(cb.greaterThanOrEqualTo(root.get("transmitTime"), s)));
            Optional.ofNullable(request.getTransmitEndTime()).ifPresent(s -> predicates.add(cb.lessThan(root.get("transmitTime"), s)));
            return query.where(predicates.toArray(Predicate[]::new)).getRestriction();
        });
        if (request.getPage() != null){
            Page<MagicSnapshotEntity> entityPage = snapshotRepository.findAll(specification, request.createPageRequest());
            response.initPage(request.getPage());
            response.setElements(entityPage.getContent().stream().map(entity -> DomainFactory.convert(entity, MagicSnapshotBo.class)).toList());
            response.getPage().setTotalElements(entityPage.getTotalElements());
            response.getPage().setTotalPages(entityPage.getTotalPages());
            response.getPage().setNext(entityPage.hasNext());
        }else {
            List<MagicSnapshotEntity> entities = snapshotRepository.findAll(specification);
            response.setElements(entities.stream().map(entity -> DomainFactory.convert(entity, MagicSnapshotBo.class)).toList());
        }
        return response;
    }

    @Autowired
    public void setSnapshotRepository(MagicSnapshotRepository snapshotRepository) {
        this.snapshotRepository = snapshotRepository;
    }
}
