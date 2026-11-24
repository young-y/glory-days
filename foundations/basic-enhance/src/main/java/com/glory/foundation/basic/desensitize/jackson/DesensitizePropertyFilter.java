/*
 * Copyright (c) 2025. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.foundation.basic.desensitize.jackson;
import com.glory.foundation.basic.crypto.domain.CryptoWrapper;
import com.glory.foundation.basic.desensitize.DesensitizeHelper;
import com.glory.foundation.basic.desensitize.rule.DesensitizeRule;
import tools.jackson.core.JsonGenerator;
import tools.jackson.databind.SerializationContext;
import tools.jackson.databind.ser.BeanPropertyWriter;
import tools.jackson.databind.ser.PropertyWriter;
import tools.jackson.databind.ser.jdk.MapProperty;
import tools.jackson.databind.ser.std.SimpleBeanPropertyFilter;

/**
 * @author : YY
 * @date : 2025/12/18
 * @descprition :
 *	map
 */

public class DesensitizePropertyFilter extends SimpleBeanPropertyFilter {

	@Override
	protected boolean include(PropertyWriter writer) {
		return DesensitizeHelper.include(writer.getName())&&super.include(writer);
	}

	@Override
	protected boolean include(BeanPropertyWriter writer) {
		return DesensitizeHelper.include(writer.getName())&&super.include(writer);
	}

	@Override
	public void serializeAsProperty(Object pojo, JsonGenerator jgen, SerializationContext provider, PropertyWriter writer) throws Exception {
		if (writer instanceof MapProperty) {
			String name = writer.getName();
			Object value = ((MapProperty) writer).getValue();
			if (value instanceof String str){
				if (DesensitizeHelper.match(name)){
					DesensitizeRule rule = DesensitizeHelper.findRule(name);
					if (null != rule){
						CryptoWrapper context = rule.generate();
						context.setText(str);
						((MapProperty) writer).setValue(DesensitizeHelper.desensitize(context));
					}
				}
			}
		}
		super.serializeAsProperty(pojo, jgen, provider, writer);
	}
}
