/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.spark.domain.core.bo;


import com.glory.foundation.basic.domain.BooleanEnum;

/**
 * @author : YY
 * @date : 2026/1/9
 * @descprition :
 *
 */

public class SparkTypeBo extends AbstractSparkDomainBo {
	private Long listId;
	private String type;
	private String name;
	private String description;
	private BooleanEnum sync = BooleanEnum.True;
	{
		ignoredProperties.add("type");
	}

	public Long getListId() {
		return listId;
	}

	public void setListId(Long listId) {
		this.listId = listId;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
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

	public BooleanEnum getSync() {
		return sync;
	}

	public void setSync(BooleanEnum sync) {
		this.sync = sync;
	}


	/**
	 * @return
	 */
	@Override
	public Long getPrimaryId() {
		return getListId();
	}
}
