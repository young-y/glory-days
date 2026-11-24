/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.magic.domain.snapshot;

import com.glory.foundation.data.model.domain.bo.DomainBoWithDynamicFields;
import com.glory.magic.domain.type.MagicStatus;

import java.time.LocalDateTime;

/**
 * @author YY
 * @date 2026/11/23
 * @description: TODO
 */
public class MagicSnapshotBo extends DomainBoWithDynamicFields {
    private Long listId;
    private Long planId;
    private Long relatedId;
    private String planCode;
    private String requestContent;
    private String resultContent;
    private LocalDateTime transmitTime;
    private String tenant;
    private MagicStatus status;
    private String message;

    public Long getListId() {
        return listId;
    }

    public void setListId(Long listId) {
        this.listId = listId;
    }

    public Long getPlanId() {
        return planId;
    }

    public void setPlanId(Long planId) {
        this.planId = planId;
    }

    public Long getRelatedId() {
        return relatedId;
    }

    public void setRelatedId(Long relatedId) {
        this.relatedId = relatedId;
    }

    public String getPlanCode() {
        return planCode;
    }

    public void setPlanCode(String planCode) {
        this.planCode = planCode;
    }

    public String getRequestContent() {
        return requestContent;
    }

    public void setRequestContent(String requestContent) {
        this.requestContent = requestContent;
    }

    public String getResultContent() {
        return resultContent;
    }

    public void setResultContent(String resultContent) {
        this.resultContent = resultContent;
    }

    public LocalDateTime getTransmitTime() {
        return transmitTime;
    }

    public void setTransmitTime(LocalDateTime transmitTime) {
        this.transmitTime = transmitTime;
    }

    public String getTenant() {
        return tenant;
    }

    public void setTenant(String tenant) {
        this.tenant = tenant;
    }

    public MagicStatus getStatus() {
        return status;
    }

    public void setStatus(MagicStatus status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    @Override
    public Long getPrimaryId() {
        return 0L;
    }
}
