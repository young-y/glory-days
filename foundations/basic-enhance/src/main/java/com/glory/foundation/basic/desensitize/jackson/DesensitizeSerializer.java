/*
 * Copyright (c) 2025. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.foundation.basic.desensitize.jackson;

import com.glory.foundation.basic.crypto.domain.CryptoWrapper;
import com.glory.foundation.basic.desensitize.Desensitize;
import com.glory.foundation.basic.desensitize.DesensitizeHelper;
import tools.jackson.core.JacksonException;
import tools.jackson.core.JsonGenerator;
import tools.jackson.databind.BeanProperty;
import tools.jackson.databind.SerializationContext;
import tools.jackson.databind.ValueSerializer;

import java.io.IOException;
import java.util.Objects;

/**
 * @author : YY
 * @date : 2025/12/22
 * @descprition :
 *
 */

public class DesensitizeSerializer extends ValueSerializer<String> {

	/**
	 * @param prov     Serializer provider to use for accessing config, other serializers
	 * @param property Method or field that represents the property
	 *                 (and is used to access value to serialize).
	 *                 Should be available; but there may be cases where caller cannot provide it and
	 *                 null is passed instead (in which case impls usually pass 'this' serializer as is)
	 * @return
	 */
	@Override
	public ValueSerializer<?> createContextual(SerializationContext prov, BeanProperty property)  {
		if (Objects.isNull(property)) {
			return prov.findNullValueSerializer(null);
		}
		Desensitize desensitize = property.getAnnotation(Desensitize.class);
		if (null != desensitize) {
			CryptoWrapper context = CryptoWrapper.of(desensitize);
			context.setJavaType(property.getType());
			context.setName(property.getName());
			return new DesensitizeAnnotationSerializer(context);
		}
		return prov.findPrimaryPropertySerializer(property.getType(), property);
	}

	@Override
	public void serialize(String value, tools.jackson.core.JsonGenerator gen, SerializationContext ctxt) throws JacksonException {

	}

	public static class DesensitizeAnnotationSerializer extends ValueSerializer<Object> {
		private final CryptoWrapper wrapper;

		public DesensitizeAnnotationSerializer(CryptoWrapper wrapper) {
			this.wrapper = wrapper;
		}

		@Override
		public void serialize(Object value, JsonGenerator gen, SerializationContext ctxt) throws JacksonException {
			if (value instanceof String){
				wrapper.setText((String) value);
				value= DesensitizeHelper.desensitize(wrapper);
			}
			ctxt.findPrimaryPropertySerializer(wrapper.getJavaType(),null).serialize(value,gen,ctxt);
		}
	}
}
