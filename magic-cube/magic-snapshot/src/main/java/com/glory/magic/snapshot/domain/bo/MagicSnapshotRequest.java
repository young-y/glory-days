/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.magic.snapshot.domain.bo;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.glory.foundation.data.model.domain.page.GloryPageRequest;
import com.glory.magic.domain.type.MagicStatus;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @author YY
 * @date 2026/11/23
 * @description: TODO
 */
public class MagicSnapshotRequest extends GloryPageRequest {
    private Long planId;
    private String planCode;
    private MagicStatus status;
    private List<MagicStatus> statuses;
    private LocalDateTime transmitStartTime;
    private LocalDateTime transmitEndTime;

    public Long getPlanId() {
        return planId;
    }

    public void setPlanId(Long planId) {
        this.planId = planId;
    }

    public String getPlanCode() {
        return planCode;
    }

    public void setPlanCode(String planCode) {
        this.planCode = planCode;
    }

    public MagicStatus getStatus() {
        return status;
    }

    public void setStatus(MagicStatus status) {
        this.status = status;
    }

    public List<MagicStatus> getStatuses() {
        return statuses;
    }

    public void setStatuses(List<MagicStatus> statuses) {
        this.statuses = statuses;
    }

    public LocalDateTime getTransmitStartTime() {
        return transmitStartTime;
    }

    public void setTransmitStartTime(LocalDateTime transmitStartTime) {
        this.transmitStartTime = transmitStartTime;
    }

    public LocalDateTime getTransmitEndTime() {
        return transmitEndTime;
    }

    public void setTransmitEndTime(LocalDateTime transmitEndTime) {
        this.transmitEndTime = transmitEndTime;
    }

    @JsonIgnore
    public PageRequest createPageRequest() {
        if (CollectionUtils.isEmpty(getPage().getSortProperties())) {
            return PageRequest.of(getPage().getNumber(), getPage().getSize());
        } else {
            return PageRequest.of(getPage().getNumber(), getPage().getSize(), getPage().isDesc() ? Sort.Direction.DESC : Sort.Direction.ASC, getPage().getSortProperties().toArray(String[]::new));
        }
    }
}
