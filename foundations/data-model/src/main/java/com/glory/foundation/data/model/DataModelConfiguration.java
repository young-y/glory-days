/*
 * Copyright (c) 2025. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.foundation.data.model;

import com.glory.foundation.basic.context.ScopedContext;
import com.glory.foundation.data.model.domain.audit.AuditAware;
import com.glory.foundation.data.model.domain.converter.DomainConverter;
import com.glory.foundation.data.model.resource.ResourceLoader;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * @author : YY
 * @date : 2025/11/10
 * @descprition :
 *
 */
@Configuration
@ComponentScan
public class DataModelConfiguration {

	@Value("${glory.default.user-id:1}")
	private long defaultUserId;

	@Bean
	@ConditionalOnMissingBean
	public AuditAware auditAware() {
		return (a) -> {
			Long userId = ScopedContext.getUserId();
			Long primaryId = a.getPrimaryId();
			if (null == primaryId &&(null == a.getCreateBy() || 0 == a.getCreateBy())) {
                a.setCreateBy(Objects.requireNonNullElseGet(userId, () -> defaultUserId));
			}
			LocalDateTime now = LocalDateTime.now();
			if (null ==primaryId&&null == a.getCreateTime()) {
				a.setCreateTime(now);
			}
			a.setModifiedBy(Objects.requireNonNullElseGet(userId, () -> defaultUserId));
			a.setModifiedTime(now);
		};
	}

	@Bean
	@ConditionalOnMissingBean(DomainConverter.class)
	public DomainConverter<?,?> domainConverter(){
		return o-> o;
	}

	@Bean
	@ConditionalOnMissingBean
	public ResourceLoader resourceLoader(){
		return ()->{};
	}
}
