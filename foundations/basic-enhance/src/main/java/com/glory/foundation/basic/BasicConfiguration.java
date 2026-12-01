/*
 * Copyright (c) 2025. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.foundation.basic;


import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.module.SimpleModule;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateDeserializer;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateSerializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalTimeSerializer;
import com.glory.foundation.basic.context.*;
import com.glory.foundation.basic.desensitize.condition.DesensitizePredicate;
import com.glory.foundation.basic.formater.DateFormater;
import com.glory.foundation.basic.formater.GloryDateFormater;
import com.glory.foundation.basic.formater.GloryObjectFormater;
import com.glory.foundation.basic.formater.ObjectFormater;
import org.apache.catalina.connector.RequestFacade;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.autoconfigure.jackson.Jackson2ObjectMapperBuilderCustomizer;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/**
 * @author : YY
 * @date : 2025/11/27
 * @descprition :
 *
 */
@Configuration
@ComponentScan
public class BasicConfiguration {

	public static final String DESENSITIZE_ACTIVITY = "DESENSITIZE_ACTIVITY";

	@Value("${spring.jackson.date-format:yyyy-MM-dd HH:mm:ss}")
	private String dateFormat;

	@Value("${glory.context.tenant:GLORY}")
	private String defaultTenantCode;
	@Value("${glory.context.userId:100}")
	private Long defaultUserId;
	@Value("${spring.task.execution.thread-name-prefix:glory-virtual-}")
	private String virtualThreadNamePrefix ;
	@Value("${spring.task.execution.virtual-thread-start:1}")
	private long virtualThreadStart ;
	@Value("${glory.async.executor.max-pool-size:50}")
	private int maxPoolSize;
	@Value("${glory.async.executor.core-pool-size:20}")
	private int corePoolSize;
	@Value("${glory.async.executor.queue-capacity:20}")
	private int queueCapacity;
	@Value("${glory.async.executor.thread-name-prefix:async-}")
	private String asyncThreadNamePrefix ;

	@Bean
	@ConditionalOnMissingBean
	public ObjectFormater objectFormater(){
		return new GloryObjectFormater();
	}

	@Bean
	@ConditionalOnMissingBean
	public DateFormater dateFormater(){
		return new GloryDateFormater();
	}

	@Bean
	@ConditionalOnMissingBean
	public DesensitizePredicate desensitizePredicate(){
		return ()-> AppContext.get(DESENSITIZE_ACTIVITY, true);
	}

	@Bean
	@ConditionalOnMissingBean
	public AppContextInitializer appContextInitializer(){
		return (request)->{
			String userId = ((RequestFacade) request).getHeader("x-glory-user-id");
			BaseUser user = new BaseUser();
			if(userId != null){
				user.setUserId(Long.parseLong(userId));
			}else {
				user.setUserId(defaultUserId);
			}
			String tenantCode = ((RequestFacade) request).getHeader("x-glory-tenant-code");
			BaseTenant tenant = new BaseTenant();
			if(tenantCode != null){
				tenant.setCode(tenantCode);
			}else {
				tenant.setCode(defaultTenantCode);
			}
			user.setTenant( tenant);
			String traceId = ((RequestFacade) request).getHeader("x-glory-trace-id");
			if(traceId == null){
				traceId = UUID.randomUUID().toString();
			}
			String authorization = ((RequestFacade) request).getHeader("x-glory-authorization");
			return new BaseContext(traceId, authorization, user, tenant);
		};
	}

	@Bean
	@ConditionalOnProperty(name = "glory.context.filter.enabled",havingValue = "true",matchIfMissing = true)
	public AppContextFilter appContextFilter(){
		return new AppContextFilter();
	}

	@Bean
	@ConditionalOnProperty(name = "glory.context.filter.enabled",havingValue = "true",matchIfMissing = true)
	public FilterRegistrationBean<AppContextFilter> appContextFilterBean(AppContextFilter appContextFilter) {
		FilterRegistrationBean<AppContextFilter> filter = new FilterRegistrationBean<>();
		filter.setName("appContextFilter");
		filter.setFilter(appContextFilter);
		filter.setOrder(100);
		return filter;
	}

	@Bean
	@ConditionalOnMissingBean
	public ObjectMapper objectMapper(ObjectFormater objectFormater){
		return objectFormater.provide();
	}
	@Bean
	@ConditionalOnMissingBean
	public Jackson2ObjectMapperBuilderCustomizer jsonMapperBuilderCustomizer(){
		return (builder)-> {
			builder.simpleDateFormat(dateFormat);
			builder.serializationInclusion(JsonInclude.Include.NON_NULL);
			builder.modules(initDateFormat());
		};
	}
	private SimpleModule initDateFormat() {
		SimpleModule simpleModule = new SimpleModule();
		simpleModule.addSerializer(Long.class, ToStringSerializer.instance);
		simpleModule.addSerializer(Long.TYPE, ToStringSerializer.instance);
		//LocalDateTime
		DateTimeFormatter pattern = DateTimeFormatter.ofPattern(dateFormat);
		simpleModule.addSerializer(LocalDateTime.class, new LocalDateTimeSerializer(pattern));
		simpleModule.addDeserializer(LocalDateTime.class, new LocalDateTimeDeserializer(pattern));
		//LocalDate
		simpleModule.addSerializer(LocalDate.class, new LocalDateSerializer(pattern));
		simpleModule.addDeserializer(LocalDate.class, new LocalDateDeserializer(pattern));
		//LocalTime
		simpleModule.addSerializer(LocalTime.class, new LocalTimeSerializer(pattern));
		simpleModule.addDeserializer(LocalTime.class, new LocalTimeDeserializer(pattern));
		//Date
		return simpleModule;
	}

	@Bean
	@ConditionalOnMissingBean(name = "virtualExecutor")
	public Executor virtualExecutor(){
		ThreadFactory factory = Thread.ofVirtual().name(virtualThreadNamePrefix, virtualThreadStart).factory();
		return Executors.newThreadPerTaskExecutor(factory);
	}



    @Bean("asyncExecutor")
    @ConditionalOnMissingBean(name = "asyncExecutor")
    public Executor asyncExecutor(){
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        executor.setCorePoolSize(corePoolSize);
        executor.setMaxPoolSize(maxPoolSize);
        executor.setQueueCapacity(queueCapacity);
        executor.setThreadNamePrefix(asyncThreadNamePrefix);
        executor.setTaskDecorator((r)->{
            Map<String, Object> contextMap = GloryThreadContextHolder.getContextMap();
			return ()->{
                try{
                    GloryThreadContextHolder.setMap(contextMap);
                    r.run();
                }finally {
                    GloryThreadContextHolder.clear();
                }
            };
        });
        return executor;
    }
}
