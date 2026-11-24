/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.spark.resource.domain.bo;


import com.fasterxml.jackson.annotation.JsonIgnore;
import com.glory.foundation.basic.domain.BooleanEnum;
import com.glory.foundation.data.model.domain.page.GloryPageRequest;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.util.CollectionUtils;

/**
 * @author : YY
 * @date : 2026/1/12
 * @descprition :
 *
 */

public class ResourceRequest extends GloryPageRequest {
	private String sparkCode;
	private String name;
	private String type;
	private String taskCode;
	private BooleanEnum status = BooleanEnum.True;
	private String templateCode;
	private boolean full = false;

	public String getSparkCode() {
		return sparkCode;
	}

	public void setSparkCode(String sparkCode) {
		this.sparkCode = sparkCode;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getTaskCode() {
		return taskCode;
	}

	public void setTaskCode(String taskCode) {
		this.taskCode = taskCode;
	}

	public BooleanEnum getStatus() {
		return status;
	}

	public void setStatus(BooleanEnum status) {
		this.status = status;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getTemplateCode() {
		return templateCode;
	}

	public void setTemplateCode(String templateCode) {
		this.templateCode = templateCode;
	}

	@JsonIgnore
	public PageRequest createPageRequest() {
		if (CollectionUtils.isEmpty(getPage().getSortProperties())) {
			return PageRequest.of(getPage().getNumber(), getPage().getSize());
		} else {
			return PageRequest.of(getPage().getNumber(), getPage().getSize(), getPage().isDesc() ? Sort.Direction.DESC : Sort.Direction.ASC, getPage().getSortProperties().toArray(String[]::new));
		}
	}

    public boolean isFull() {
        return full;
    }

    public void setFull(boolean full) {
        this.full = full;
    }
}
