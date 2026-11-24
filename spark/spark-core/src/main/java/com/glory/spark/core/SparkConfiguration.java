/*
 * Copyright (c) 2025. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.spark.core;

import com.glory.foundation.basic.context.SpringYamlPropertySourceFactory;
import com.glory.spark.core.component.controller.TypeController;
import com.glory.spark.core.component.controller.impl.DefaultTypeController;
import com.glory.spark.core.component.provider.SparkTaskGenerator;
import com.glory.spark.core.component.provider.SparkTypeGenerator;
import com.glory.spark.core.domain.SparkCodeSpec;
import com.glory.spark.core.domain.SparkTaskSpec;
import com.glory.spark.core.launcher.SparkLauncher;
import com.glory.spark.core.launcher.impl.DefaultSparkLauncher;
import com.glory.spark.core.service.impl.LocalSparkResourceServiceImpl;
import com.glory.spark.core.service.impl.LocalStorageContentServiceImpl;
import com.glory.spark.core.snapshot.listener.DefaultSnapshotListener;
import com.glory.spark.core.snapshot.listener.SnapshotListener;
import com.glory.spark.domain.content.service.StorageContentService;
import com.glory.spark.domain.core.service.SparkResourceService;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.annotation.Order;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import java.util.List;

/**
* @date : 2025/11/5
* @author : YY
* @descprition :
*
*/

@Configuration
@ComponentScan
@EntityScan
@EnableJpaRepositories
@PropertySource(value = "classpath:spark-core.yml",factory = SpringYamlPropertySourceFactory.class)
public class SparkConfiguration {

//    @Value("${spark.executor.max-pool-size:50}")
//    private int maxPoolSize;
//    @Value("${spark.executor.core-pool-size:20}")
//    private int corePoolSize;
//    @Value("${spark.executor.queue-capacity:20}")
//    private int queueCapacity;

//    @Bean("sparkExecutor")
//    @ConditionalOnMissingBean(name = "sparkExecutor")
//    public Executor sparkExecutor(){
//        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
//        executor.setCorePoolSize(corePoolSize);
//        executor.setMaxPoolSize(maxPoolSize);
//        executor.setQueueCapacity(queueCapacity);
//        executor.setThreadNamePrefix("spark-");
//        executor.setTaskDecorator((r)->{
//            Map<String, Object> contextMap = GloryThreadContextHolder.getContextMap();
//            return ()->{
//                try{
//                    GloryThreadContextHolder.setMap(contextMap);
//                    r.run();
//                }finally {
//                    GloryThreadContextHolder.clear();
//                }
//            };
//        });
//        return executor;
//    }

    @Bean
    @ConditionalOnMissingBean
    public SparkLauncher sparkLauncher(){
        return new DefaultSparkLauncher();
    }

    @Bean
    @ConditionalOnMissingBean
	@Order(9)
    public SnapshotListener snapshotListener(){
        return new DefaultSnapshotListener();
    }

	@Bean
    @Order(9999)
    public TypeController typeController(){
        return new DefaultTypeController();
    }

    @Bean
    @ConditionalOnMissingBean
    public SparkTypeGenerator sparkTypeGenerator(){
        return (context)->{
            SparkCodeSpec desc = new SparkCodeSpec();
            desc.setSparkCode(context.getSparkCode());
            desc.setType(context.getType());
            desc.setContext(context);
            return List.of(desc);
        };
    }
	@Bean
	@ConditionalOnMissingBean
	public SparkTaskGenerator sparkTaskGenerator(){
		return context -> {
			SparkTaskSpec desc = new SparkTaskSpec();
			desc.setSparkCode(context.getSparkCode());
			desc.setType(context.getType());
			desc.setTaskCode(context.getTaskCode());
			desc.setContext(context);
			return List.of(desc);
		};
	}

    @Bean
    @ConditionalOnMissingBean
    public SparkResourceService sparkResourceService(){
        return new LocalSparkResourceServiceImpl();
    }

    @Bean
    @ConditionalOnMissingBean
    public StorageContentService storageContentService(){
        return new LocalStorageContentServiceImpl();
    }
}
