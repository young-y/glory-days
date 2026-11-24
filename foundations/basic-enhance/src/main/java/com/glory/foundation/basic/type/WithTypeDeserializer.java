/*
 * Copyright (c) 2025. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.foundation.basic.type;

import tools.jackson.core.JacksonException;
import tools.jackson.core.JsonParser;
import tools.jackson.databind.BeanProperty;
import tools.jackson.databind.DeserializationContext;
import tools.jackson.databind.ValueDeserializer;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * @author : YY
 * @date : 2025/11/29
 * @descprition :
 *
 */

public class WithTypeDeserializer extends ValueDeserializer<Object>{

	@SuppressWarnings({"unchecked", "rawtypes"})
	@Override
	public ValueDeserializer<?> createContextual(DeserializationContext ctxt, BeanProperty property) {
		if (Objects.nonNull(property)) {
			WithType annotation = property.getAnnotation(WithType.class);
			if (null != annotation) {
				Class<?> rawClass = property.getType().getRawClass();
				WithTypeReference reference = new WithTypeReference(property);
				Function<Object, Object> transmit = null;
				if (Set.class.isAssignableFrom(rawClass)) {
					transmit = (objects) -> {
						if (objects instanceof Set os) {
							return os.stream().map(o -> {
								if (o instanceof WithTypeObject ot) {
									return ot.getRawTypeObject();
								}
								return o;
							}).collect(Collectors.toSet());
						}
						return objects;
					};
				} else if (List.class.isAssignableFrom(rawClass)) {
					transmit = (objects) -> {
						if (objects instanceof List os) {
							return os.stream().map(o -> {
								if (o instanceof WithTypeObject ot) {
									return ot.getRawTypeObject();
								}
								return o;
							}).toList();
						}
						return objects;
					};
				} else if (Map.class.isAssignableFrom(rawClass)) {
					transmit = (objects) -> {
						if (objects instanceof Map os) {
							Map map = new HashMap();
							os.forEach((k, v) -> {
								if (v instanceof WithTypeObject ot) {
									map.put(k, ot.getRawTypeObject());
								} else {
									map.put(k, v);
								}
							});
							return map;
						}
						return objects;
					};
				}else {
					reference.setRawClass(WithTypeObject.class);
					transmit = object -> {
						if (object instanceof WithTypeObject ot){
								return ot.getRawTypeObject();
						}
						return object;
					};
				}
				reference.setTransmit(transmit);
				return new ObjectWithTypeDeserializer(reference);
			}
		}
		return ctxt.findContextualValueDeserializer(property.getType(), property);
	}

	@Override
	public Object deserialize(JsonParser p, DeserializationContext ctxt) throws JacksonException {
		return null;
	}

	public static class ObjectWithTypeDeserializer extends ValueDeserializer<Object> {

		private final WithTypeReference reference;

		public ObjectWithTypeDeserializer(WithTypeReference reference) {
			this.reference = reference;
		}
		@Override
		public Object deserialize(JsonParser p, DeserializationContext ctxt)  {
			ValueDeserializer<Object> deserializer = ctxt.findContextualValueDeserializer(reference.getJavaType(), null);
			Object object = deserializer.deserialize(p, ctxt);
			return reference.getTransmit().apply(object);
		}
	}
}
