/*
 * Copyright (c) 2025. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.spark.core.compensate.service.remote.impl;

import com.glory.foundation.client.restclient.domain.HttpRequestSpec;
import com.glory.foundation.client.restclient.domain.HttpURISpec;
import com.glory.foundation.client.restclient.service.AbstractRestClientService;
import com.glory.spark.core.compensate.model.CompensateDetail;
import com.glory.spark.core.compensate.model.CompensateResponse;
import com.glory.spark.core.compensate.service.remote.CompensateRemoteService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import static com.glory.spark.core.context.SparkConstant.SPARK_HTTP_HOST;

/**
 * @author : YY
 * @date : 2025/12/3
 * @descprition :
 *
 */
@Component
public class CompensateRemoteImpl extends AbstractRestClientService implements CompensateRemoteService {
	@Value("${spark.http.compensate.process}")
	private String doProcessCompensateUri;

	/**
	 * @param item
	 * @return
	 */
	@Override
	public CompensateResponse process(CompensateDetail item) {
		return exchange(HttpRequestSpec.Builder.POST()
				.request( item)
				.httpUri(HttpURISpec.Builder.http()
						.environment(environment)
						.host(buildKey(SPARK_HTTP_HOST, item.getAppName()), item.getAppName())
						.path(doProcessCompensateUri)
						.build())
				.build(CompensateResponse.class));

	}

}
