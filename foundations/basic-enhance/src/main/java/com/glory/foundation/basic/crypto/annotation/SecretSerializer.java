/*
 * Copyright (c) 2025. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.foundation.basic.crypto.annotation;

import com.glory.foundation.basic.crypto.CryptoHelper;
import com.glory.foundation.basic.crypto.domain.CryptoWrapper;
import tools.jackson.core.JacksonException;
import tools.jackson.core.JsonGenerator;
import tools.jackson.databind.BeanProperty;
import tools.jackson.databind.SerializationContext;
import tools.jackson.databind.ValueSerializer;
import java.util.Objects;

/**
 * @author : YY
 * @date : 2025/12/13
 * @descprition :
 *
 */

public class SecretSerializer extends ValueSerializer<String> {

	@Override
	public ValueSerializer<?> createContextual(SerializationContext prov, BeanProperty property) {
		if (Objects.isNull(property)){
			return prov.findNullValueSerializer(null);
		}
		Secret secret = property.getAnnotation(Secret.class);
		if (null !=secret ){
			return new SecretAnnotationSerializer(new SecretReference(secret,property.getType()));
		}
		return prov.findValueSerializer(property.getType());
	}

	@Override
	public void serialize(String value, JsonGenerator gen, SerializationContext ctxt) throws JacksonException {

	}

	public static class SecretAnnotationSerializer extends ValueSerializer<Object>{

		private final SecretReference reference;

		public SecretAnnotationSerializer(SecretReference reference) {
			this.reference = reference;
		}

		@Override
		public void serialize(Object value, JsonGenerator gen, SerializationContext ctxt) throws JacksonException {
			if (value instanceof String){
				CryptoWrapper wrapper = CryptoWrapper.of(reference.getSecret(),value.toString());
				value = CryptoHelper.encrypt(wrapper);
			}
			ctxt.findPrimaryPropertySerializer(reference.getJavaType(),null).serialize(value, gen, ctxt);
		}
	}
}
