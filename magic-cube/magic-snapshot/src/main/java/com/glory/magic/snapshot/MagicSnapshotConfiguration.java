/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.magic.snapshot;

import com.glory.magic.domain.snapshot.MagicSnapshotBo;
import com.glory.magic.domain.service.MagicCompensateService;
import org.jspecify.annotations.NonNull;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

/**
 * @author YY
 * @date 2026/11/23
 * @description: TODO
 */
@Configuration
@ComponentScan
@EntityScan
@EnableJpaRepositories
public class MagicSnapshotConfiguration {

    @Bean
    @ConditionalOnMissingBean
    public MagicCompensateService magicCompensateService(){
        return new MagicCompensateService() {
            @Override
            public void process(@NonNull MagicSnapshotBo snapshot) {

            }
        };
    }

}
