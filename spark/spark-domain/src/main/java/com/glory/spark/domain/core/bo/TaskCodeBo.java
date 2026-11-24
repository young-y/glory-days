/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.spark.domain.core.bo;


import com.glory.foundation.basic.domain.BooleanEnum;
import java.time.LocalDateTime;

/**
 * @author : YY
 * @date : 2026/1/9
 * @descprition :
 *
 */

public class TaskCodeBo extends AbstractSparkDomainBo {

	private Long listId;
	private Long codeId;
	private Long typeId;
	private String code;
	private String name;
	private String description;
	private String templateCode;
	private String category;
	private BooleanEnum sync = BooleanEnum.True;
	private String exceptionStrategy;
	private LocalDateTime startEffectiveTime;
	private LocalDateTime endEffectiveTime;
//	private SparkTypeBo sparkType;
//	@JsonIgnore
	private SparkCodeBo sparkCode;
	{
//		ignoredProperties.add("sparkType");
		ignoredProperties.add("sparkCode");
		ignoredProperties.add("code");
	}

	public Long getListId() {
		return listId;
	}

	public void setListId(Long listId) {
		this.listId = listId;
	}

	public Long getCodeId() {
		return codeId;
	}

	public void setCodeId(Long codeId) {
		this.codeId = codeId;
	}

	public Long getTypeId() {
		return typeId;
	}

	public void setTypeId(Long typeId) {
		this.typeId = typeId;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getTemplateCode() {
		return templateCode;
	}

	public void setTemplateCode(String templateCode) {
		this.templateCode = templateCode;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public void setSync(BooleanEnum sync) {
		this.sync = sync;
	}

	public BooleanEnum getSync() {
		return sync;
	}

	public String getExceptionStrategy() {
		return exceptionStrategy;
	}

	public void setExceptionStrategy(String exceptionStrategy) {
		this.exceptionStrategy = exceptionStrategy;
	}

	public LocalDateTime getStartEffectiveTime() {
		return startEffectiveTime;
	}

	public void setStartEffectiveTime(LocalDateTime startEffectiveTime) {
		this.startEffectiveTime = startEffectiveTime;
	}

	public LocalDateTime getEndEffectiveTime() {
		return endEffectiveTime;
	}

	public void setEndEffectiveTime(LocalDateTime endEffectiveTime) {
		this.endEffectiveTime = endEffectiveTime;
	}

//	public SparkTypeBo getSparkType() {
//		return sparkType;
//	}
//
//	public void setSparkType(SparkTypeBo sparkType) {
//		if (sparkType != null){
//			this.sparkType = sparkType;
//			setTypeId(sparkType.getListId());
//		}
//	}

	public SparkCodeBo getSparkCode() {
		return sparkCode;
	}

	public void setSparkCode(SparkCodeBo sparkCode) {
		if (sparkCode != null){
			this.sparkCode = sparkCode;
			setCodeId(sparkCode.getListId());
		}
	}

	/**
	 * @return
	 */
	@Override
	public Long getPrimaryId() {
		return getListId();
	}

}
