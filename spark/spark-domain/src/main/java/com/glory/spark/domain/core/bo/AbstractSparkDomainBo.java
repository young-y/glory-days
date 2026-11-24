/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.spark.domain.core.bo;

import com.glory.foundation.basic.domain.BooleanEnum;
import com.glory.foundation.data.model.domain.bo.DomainBoWithDynamicFields;

/**
 * @author YY
 * @date 2026/11/10
 * @description: TODO
 */
public abstract class AbstractSparkDomainBo extends DomainBoWithDynamicFields {
    private String tenant;
    private BooleanEnum status = BooleanEnum.True;

    public String getTenant() {
        return tenant;
    }

    public void setTenant(String tenant) {
        this.tenant = tenant;
    }

    public BooleanEnum getStatus() {
        return status;
    }

    public void setStatus(BooleanEnum status) {
        this.status = status;
    }
}
