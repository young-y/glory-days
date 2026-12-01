/*
 * Copyright (c) 2025. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.foundation.basic.formater;


import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.core.StreamReadFeature;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.json.JsonMapper;
import com.fasterxml.jackson.databind.module.SimpleModule;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateDeserializer;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateSerializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalTimeSerializer;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

/**
 * @author : YY
 * @date : 2025/11/25
 * @descprition :
 *
 */
public class GloryObjectFormater implements ObjectFormater {
	private ObjectMapper mapper;
	@Value("${spring.jackson.date-format:yyyy-MM-dd HH:mm:ss}")
	private String dateFormat;

	@PostConstruct
	public void initialize() {
		if (null == mapper) {
			JsonMapper.Builder builder = provideNew();
			mapper=builder.build();
		}
	}

	/**
	 * @return
	 */
	@Override
	public ObjectMapper provide() {
		if (null == mapper) {
			synchronized (GloryObjectFormater.class){
				initialize();
			}
		}
		return mapper;
	}

	@Override
	public JsonMapper.Builder provideNew() {
		return JsonMapper.builder()

//				.changeDefaultPropertyInclusion(inclusion
//						-> inclusion.withValueInclusion(JsonInclude.Include.NON_NULL))
				.addModule(initDateFormat())
				.withConfigOverride(Instant.class,o->o.setFormat(JsonFormat.Value.forPattern(dateFormat)))
//				.defaultFormat(JsonFormat.Value.forPattern(dateFormat))
				.enable(StreamReadFeature.IGNORE_UNDEFINED)
				.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)
				.propertyNamingStrategy(PropertyNamingStrategies.LOWER_CAMEL_CASE)
				;
	}

	private SimpleModule initDateFormat() {
		SimpleModule simpleModule = new SimpleModule();
		simpleModule.addSerializer(Long.class, ToStringSerializer.instance);
		simpleModule.addSerializer(Long.TYPE, ToStringSerializer.instance);
		//LocalDateTime
		simpleModule.addSerializer(LocalDateTime.class, new LocalDateTimeSerializer(DateTimeFormatter.ofPattern(dateFormat)));
		simpleModule.addDeserializer(LocalDateTime.class, new LocalDateTimeDeserializer(DateTimeFormatter.ofPattern(dateFormat)));
		//LocalDate
		simpleModule.addSerializer(LocalDate.class, new LocalDateSerializer(DateTimeFormatter.ofPattern(dateFormat)));
		simpleModule.addDeserializer(LocalDate.class, new LocalDateDeserializer(DateTimeFormatter.ofPattern(dateFormat)));
		//LocalTime
		simpleModule.addSerializer(LocalTime.class, new LocalTimeSerializer(DateTimeFormatter.ofPattern(dateFormat)));
		simpleModule.addDeserializer(LocalTime.class, new LocalTimeDeserializer(DateTimeFormatter.ofPattern(dateFormat)));
		//Date
		return simpleModule;
	}

}
