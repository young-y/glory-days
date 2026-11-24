/*
 * Copyright (c) 2025-2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.magic.domain.type;


import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.glory.foundation.basic.domain.PersistableEnum;
import jakarta.persistence.AttributeConverter;

/**
 * @author : YY
 * @date : 2025/11/4
 * @descprition :
 *
 */

public enum MagicStatus implements PersistableEnum<Integer> {
	Failed("failed", 0)  //failed
	, Success("success", 1)  //success
	,Compensate("compensate", 2)//compensate
	;

	private final String name;
	private final Integer value;

	private MagicStatus(String name, Integer value) {
		this.name = name;
		this.value = value;
	}

	public Integer getValue() {
		return value;
	}

	public String getName() {
		return name;
	}

	@Override
	@JsonValue
	public Integer value() {
		return getValue();
	}

	@JsonCreator
	public static MagicStatus fromPersistableValue(int value) {
		return PersistableEnum.valueOf(value, MagicStatus.class);
	}

	public static class MagicStatusConverter implements AttributeConverter<MagicStatus, Integer> {

		/**
		 * @param attribute
		 * @return
		 */
		@Override
		public Integer convertToDatabaseColumn(MagicStatus attribute) {
			return attribute.getValue();
		}

		/**
		 * @param dbData
		 * @return
		 */
		@Override
		public MagicStatus convertToEntityAttribute(Integer dbData) {
			return MagicStatus.fromPersistableValue(dbData);
		}
	}
}
