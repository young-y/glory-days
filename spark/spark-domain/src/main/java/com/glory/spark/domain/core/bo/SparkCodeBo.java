/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.spark.domain.core.bo;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @author : YY
 * @date : 2026/1/9
 * @descprition :
 *
 */

public class SparkCodeBo extends AbstractSparkDomainBo {

	private Long listId;
	private Long typeId;
	private String code;
	private String name;
	private String description;
	private String exceptionStrategy;
	private LocalDateTime startEffectiveTime;
	private LocalDateTime endEffectiveTime;
	private List<TaskCodeBo> tasks;
	private SparkTypeBo sparkType;

	{
		ignoredProperties.add("code");
		ignoredProperties.add("tasks");
		ignoredProperties.add("sparkType");
	}
	public Long getListId() {
		return listId;
	}

	public void setListId(Long listId) {
		this.listId = listId;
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

	public List<TaskCodeBo> getTasks() {
		return tasks;
	}

	public void setTasks(List<TaskCodeBo> tasks) {
		this.tasks = tasks;
//		Optional.ofNullable(tasks).ifPresent(ts -> ts.forEach(task -> task.setSparkCode(this)));
	}

	public SparkTypeBo getSparkType() {
		return sparkType;
	}

	public void setSparkType(SparkTypeBo sparkType) {
		if (sparkType != null){
			this.sparkType = sparkType;
			setTypeId(sparkType.getListId());
		}
	}

	/**
	 * @return
	 */
	@Override
	public Long getPrimaryId() {
		return listId;
	}
}
