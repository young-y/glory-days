/*
 * Copyright (c) 2025. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.spark.content;


import com.glory.foundation.basic.context.SpringYamlPropertySourceFactory;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

/**
 * @author : YY
 * @date : 2025/12/5
 * @descprition :
 *
 */

@Configuration
@ComponentScan
@EntityScan
@EnableJpaRepositories
@PropertySource(value = "classpath:spark-content.yml",factory = SpringYamlPropertySourceFactory.class)
public class ContentConfiguration {
}
