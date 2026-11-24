/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.spark.core.compensate.service.route.impl;

import com.glory.foundation.client.router.AbstractRouteService;
import com.glory.foundation.client.router.ServiceRouter;
import com.glory.spark.core.compensate.model.CompensateRequest;
import com.glory.spark.core.compensate.model.CompensateResponse;
import com.glory.spark.core.compensate.service.CompensateService;
import com.glory.spark.core.compensate.service.CompensateTransmitService;
import com.glory.spark.core.compensate.service.route.CompensateTransmitRouteService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

/**
 * @author YY
 * @date 2026/11/16
 * @description: TODO
 */
@Service
public class CompensateTransmitRouteServiceImpl extends AbstractRouteService<CompensateTransmitService> implements CompensateTransmitRouteService {
    @Override
    public CompensateResponse transmit(CompensateRequest request) {
        return select(request.getSnapshot().getAppName()).transmit(request);
    }

    @Override
    @Resource(name = "sparkHelper")
    public void setRouter(ServiceRouter router) {
        this.router = router;
    }

}
