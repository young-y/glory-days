/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.spark.core.compensate.service.remote.impl;

import com.glory.foundation.client.restclient.domain.HttpRequestSpec;
import com.glory.foundation.client.restclient.domain.HttpURISpec;
import com.glory.foundation.client.restclient.service.AbstractRestClientService;
import com.glory.spark.core.compensate.model.CompensateRequest;
import com.glory.spark.core.compensate.model.CompensateResponse;
import com.glory.spark.core.compensate.service.remote.CompensateTransmitRemoteService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import static com.glory.spark.core.context.SparkConstant.SPARK_HTTP_HOST;

/**
 * @author YY
 * @date 2026/11/16
 * @description: TODO
 */
@Service
public class CompensateTransmitRemoteServiceImpl extends AbstractRestClientService implements CompensateTransmitRemoteService {

    @Value("${spark.http.compensate.transmit:/compensate/transmit}")
    private String doTransmitLauncherUri;
    /**
     * @param request
     * @return
     */
    @Override
    public CompensateResponse transmit(CompensateRequest request) {
        return exchange(HttpRequestSpec.Builder.POST()
                .request( request)
                .httpUri(HttpURISpec.Builder.http()
                        .environment( environment)
                        .host(buildKey(SPARK_HTTP_HOST, request.getSnapshot().getAppName()),request.getSnapshot().getAppName())
                        .path(doTransmitLauncherUri)
                        .build())
                .build(CompensateResponse.class));
    }
}
