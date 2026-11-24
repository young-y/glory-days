/*
 * Copyright (c) 2025. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.foundation.data.model.domain.page;


import com.glory.foundation.basic.context.ScopedContext;
import org.springframework.util.StringUtils;

/**
 * @author : YY
 * @date : 2025/11/18
 * @descprition :
 *
 */

public class GloryPageRequest {

	private String tenant;
	protected Page page;

	public Page getPage() {
		return page;
	}

	public void setPage(Page page) {
		this.page = page;
	}

	public String getTenant() {
		return StringUtils.hasLength(tenant)?tenant: ScopedContext.getTenantCode();
	}

	public void setTenant(String tenant) {
		this.tenant = tenant;
	}
}
