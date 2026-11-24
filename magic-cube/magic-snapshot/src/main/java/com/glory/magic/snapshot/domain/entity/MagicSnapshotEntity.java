/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.magic.snapshot.domain.entity;

import com.glory.foundation.data.model.domain.entity.DomainEntityWithDynamicFields;
import com.glory.magic.domain.type.MagicStatus;
import jakarta.persistence.*;

import java.time.LocalDateTime;

/**
 * @author YY
 * @date 2026/11/23
 * @description: TODO
 */
@Entity
@Table(name = "T_MAGIC_SNAPSHOT")
public class MagicSnapshotEntity extends DomainEntityWithDynamicFields {
    @Id
    @Column(name = "LIST_ID",nullable = false, unique = true)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long listId;
    @Column(name = "PLAN_ID")
    private Long planId;
    @Column(name = "RELATED_ID")
    private Long relatedId;
    @Column(name = "PLAN_CODE")
    private String planCode;
    @Column(name = "REQUEST_CONTENT")
    private String requestContent;
    @Column(name = "RESULT_CONTENT")
    private String resultContent;
    @Column(name = "TRANSMIT_TIME",nullable = false)
    private LocalDateTime transmitTime;
    @Column(name = "TENANT")
    private String tenant;
    @Column(name = "STATUS")
    @Convert(converter = MagicStatus.MagicStatusConverter.class)
    private MagicStatus status;
    @Column(name = "MESSAGE")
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
        return getListId();
    }
}
