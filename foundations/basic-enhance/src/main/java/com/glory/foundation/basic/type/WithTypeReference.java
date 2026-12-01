
package com.glory.foundation.basic.type;


import com.fasterxml.jackson.annotation.JsonIgnore;
import org.jspecify.annotations.NonNull;
import tools.jackson.databind.BeanProperty;
import tools.jackson.databind.JavaType;
import tools.jackson.databind.type.TypeFactory;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

/**
 * @author : YY
 * @date : 2025/11/30
 * @descprition :
 *
 */

public class WithTypeReference {
	private Class<?> rawClass;
	private Function<Object,Object> transmit;
	private Class<?> elementClass = WithTypeObject.class;
	private Class<?> keyClass = String.class;
	private BeanProperty property;

	public WithTypeReference(@NonNull BeanProperty property, Function<Object, Object> transmit) {
		this.property = property;
		this.transmit = transmit;
		this.rawClass = property.getType().getRawClass();
	}

	public WithTypeReference(@NonNull BeanProperty property) {
		this.property = property;
		this.rawClass = property.getType().getRawClass();
	}

	public Class<?> getRawClass() {
		return rawClass;
	}

	public void setRawClass(Class<?> rawClass) {
		this.rawClass = rawClass;
	}

	@SuppressWarnings({"unchecked","rawtypes"})
	public Function<Object, Object> getTransmit() {
		return null !=transmit?transmit:(objects)->{
			if (objects instanceof Map os){
				Map map = new HashMap();
				os.forEach((k,v)->{
					if (v instanceof WithTypeObject ot){
						map.put(k,ot.getRawTypeObject());
					}else {
						map.put(k,v);
					}
				});
				return  map;
			}
			return objects;
		};
	}

	public void setTransmit(Function<Object, Object> transmit) {
		this.transmit = transmit;
	}

	public Class<?> getElementClass() {
		return elementClass;
	}

	public void setElementClass(Class<?> elementClass) {
		this.elementClass = elementClass;
	}

	public Class<?> getKeyClass() {
		return keyClass;
	}

	public void setKeyClass(Class<?> keyClass) {
		this.keyClass = keyClass;
	}

	public BeanProperty getProperty() {
		return property;
	}

	public void setProperty(BeanProperty property) {
		this.property = property;
	}

	@JsonIgnore
	public JavaType getJavaType(){
		if (Map.class.isAssignableFrom(rawClass)){
			return TypeFactory.createDefaultInstance().constructMapType(Map.class,keyClass,elementClass);
		}else if (Collection.class.isAssignableFrom(rawClass)){
			return TypeFactory.createDefaultInstance().constructCollectionType((Class<? extends Collection>) rawClass,elementClass);
		}
		return TypeFactory.createDefaultInstance().constructType(rawClass);
	}
}
