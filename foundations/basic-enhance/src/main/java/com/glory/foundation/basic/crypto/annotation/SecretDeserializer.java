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
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tools.jackson.core.JacksonException;
import tools.jackson.core.JsonParser;
import tools.jackson.databind.*;

import java.io.IOException;
import java.util.Objects;

/**
 * @author : YY
 * @date : 2025/12/13
 * @descprition :
 *
 */

public class SecretDeserializer extends ValueDeserializer<String>  {
	/**
	 * @param p    Parser used for reading JSON content
	 * @param ctxt Context that can be used to access information about
	 *             this deserialization activity.
	 * @return
	 * @throws IOException
	 * @throws JacksonException
	 */
	@Override
	public String deserialize(JsonParser p, DeserializationContext ctxt) throws JacksonException {
		return "";
	}

	/**
	 * @param ctxt     Deserialization context to access configuration, additional
	 *                 deserializers that may be needed by this deserializer
	 * @param property Method, field or constructor parameter that represents the property
	 *                 (and is used to assign deserialized value).
	 *                 Should be available; but there may be cases where caller cannot provide it and
	 *                 null is passed instead (in which case impls usually pass 'this' deserializer as is)
	 * @return
	 */
	@Override
	public ValueDeserializer<?> createContextual(DeserializationContext ctxt, BeanProperty property) {
		if(Objects.nonNull(property)){
			Secret secret = property.getAnnotation(Secret.class);
			if (null != secret){
				return new SecretAnnotationDeserializer(new SecretReference(secret, property.getType()));
			}
		}
		return ctxt.findContextualValueDeserializer(property.getType(), property);
	}

	public static class SecretAnnotationDeserializer extends ValueDeserializer<Object>{
		private Logger logger = LoggerFactory.getLogger(getClass());
		private final SecretReference reference;

		public SecretAnnotationDeserializer(SecretReference reference) {
			this.reference = reference;
		}

		/**
		 * @param p    Parser used for reading JSON content
		 * @param ctxt Context that can be used to access information about
		 *             this deserialization activity.
		 * @return
		 * @throws IOException
		 * @throws JacksonException
		 */
		@Override
		public Object deserialize(JsonParser p, DeserializationContext ctxt) throws  JacksonException {
			ValueDeserializer<Object> deserializer = ctxt.findContextualValueDeserializer(reference.getJavaType(), null);
			Object object = deserializer.deserialize(p, ctxt);
			if (Objects.nonNull(object)){
				Secret secret = reference.getSecret();
				if (object instanceof String){
					CryptoWrapper wrapper = CryptoWrapper.of(secret, object.toString()).setWithPrefix(true);
					return CryptoHelper.decrypt(wrapper);
				}else {
					logger.info("Secret deserializer type can't support.");
				}
			}
			return object;
		}
	}
}
