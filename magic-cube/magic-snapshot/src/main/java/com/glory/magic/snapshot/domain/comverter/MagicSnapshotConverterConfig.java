/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.magic.snapshot.domain.comverter;

import com.glory.foundation.basic.context.ScopedContext;
import com.glory.foundation.data.model.domain.converter.DomainConverter;
import com.glory.magic.domain.snapshot.MagicSnapshotBo;
import com.glory.magic.snapshot.domain.entity.MagicSnapshotEntity;
import org.springframework.beans.BeanUtils;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author YY
 * @date 2026/11/23
 * @description: TODO
 */
@Configuration
public class MagicSnapshotConverterConfig {

    @Bean
    public DomainConverter<MagicSnapshotEntity, MagicSnapshotBo> snapshotEntityToBo(){
        return new DomainConverter<MagicSnapshotEntity, MagicSnapshotBo>() {
            @Override
            public MagicSnapshotBo convert(MagicSnapshotEntity entity) {
                MagicSnapshotBo bo = new MagicSnapshotBo();
                BeanUtils.copyProperties(entity,bo,entity.getIgnorePropertiesInSync().toArray(String[]::new));
                return bo;
            }
        };
    }

    @Bean
    public DomainConverter<MagicSnapshotBo, MagicSnapshotEntity> snapshotBoToEntity(){
        return new DomainConverter<MagicSnapshotBo, MagicSnapshotEntity>() {
            @Override
            public MagicSnapshotEntity convert(MagicSnapshotBo bo) {
                MagicSnapshotEntity entity = new MagicSnapshotEntity();
                BeanUtils.copyProperties(bo,entity,bo.getIgnorePropertiesInSync().toArray(String[]::new));
                if (entity.getTenant() ==null){
                    entity.setTenant(ScopedContext.getTenantCode());
                }
                return entity;
            }
        };
    }
}
