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
import com.glory.magic.domain.type.MagicStatus;
import com.glory.magic.domain.service.MagicCompensateService;
import com.glory.magic.snapshot.domain.entity.MagicSnapshotEntity;
import com.glory.magic.snapshot.repository.MagicSnapshotRepository;
import com.glory.magic.snapshot.service.CompensateProcessService;
import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;

/**
 * @author YY
 * @date 2026/11/23
 * @description: TODO
 */
@Service
public class CompensateProcessServiceImpl implements CompensateProcessService {
    private MagicSnapshotRepository snapshotRepository;
    private MagicCompensateService compensateService;
    @Override
    public MagicSnapshotBo process(@NonNull Long listId) {
        MagicSnapshotEntity entity = snapshotRepository.findById(listId).orElse(null);
        Assert.notNull(entity, "Snapshot[%s] is not exist".formatted(listId));
        Assert.isTrue(entity.getStatus() == MagicStatus.Success, "Compensate snapshot[%s] can't process again .".formatted(listId));
        compensateService.process(DomainFactory.convert(entity, MagicSnapshotBo.class));
        entity.setStatus(MagicStatus.Compensate);
        snapshotRepository.saveAndFlush(entity);
        MagicSnapshotEntity relatedEntity = snapshotRepository.findByRelatedId(listId);
        return DomainFactory.convert(relatedEntity, MagicSnapshotBo.class);
    }

    @Autowired
    public void setCompensateService(MagicCompensateService compensateService) {
        this.compensateService = compensateService;
    }
    @Autowired
    public void setSnapshotRepository(MagicSnapshotRepository snapshotRepository) {
        this.snapshotRepository = snapshotRepository;
    }
}
