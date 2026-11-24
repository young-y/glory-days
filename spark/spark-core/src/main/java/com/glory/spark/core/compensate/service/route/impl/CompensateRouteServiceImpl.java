/*
 * Copyright (c) 2025. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.spark.core.compensate.service.route.impl;


import com.glory.foundation.client.router.AbstractRouteService;
import com.glory.foundation.client.router.ServiceRouter;
import com.glory.spark.core.compensate.model.CompensateDetail;
import com.glory.spark.core.compensate.model.CompensateResponse;
import com.glory.spark.core.compensate.service.CompensateService;
import com.glory.spark.core.compensate.service.route.CompensateRouteService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;
import org.springframework.util.Assert;

/**
 * @author : YY
 * @date : 2025/12/3
 * @descprition :
 *
 */
@Component
public class CompensateRouteServiceImpl extends AbstractRouteService<CompensateService> implements CompensateRouteService {
	/**
	 * @param item
	 * @return
	 */
	@Override
	public CompensateResponse process(CompensateDetail item) {
		Assert.notNull(item.getAppName(),"AppName is null.");
		return select(item.getAppName()).process(item);
	}



	@Override
	@Resource(name = "sparkHelper")
	public void setRouter(ServiceRouter router) {
		this.router = router;
	}
}
