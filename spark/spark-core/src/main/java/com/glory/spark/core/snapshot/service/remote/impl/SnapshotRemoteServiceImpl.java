/*
 * Copyright (c) 2025. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.spark.core.snapshot.service.remote.impl;

import com.glory.foundation.client.restclient.domain.HttpRequestSpec;
import com.glory.foundation.client.restclient.domain.HttpURISpec;
import com.glory.foundation.client.restclient.service.AbstractRestClientService;
import com.glory.spark.core.helper.SparkHelper;
import com.glory.spark.core.snapshot.domain.bo.SnapshotBo;
import com.glory.spark.core.snapshot.domain.bo.SnapshotDetailBo;
import com.glory.spark.core.snapshot.domain.rest.SnapshotRequest;
import com.glory.spark.core.snapshot.domain.rest.SnapshotResponse;
import com.glory.spark.core.snapshot.service.remote.SnapshotRemoteService;
import jakarta.annotation.Nonnull;
import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

import static com.glory.spark.core.context.SparkConstant.SPARK_HTTP_HOST;

/**
 * @author : YY
 * @date : 2025/11/24
 * @descprition :
 *
 */
@Service
public class SnapshotRemoteServiceImpl extends AbstractRestClientService implements SnapshotRemoteService {

	@Value("${spark.http.snapshot.save}")
	private String saveSnapshotUri;
	@Value("${spark.http.snapshot.find}")
	private String findByIdUri;
	@Value("${spark.http.snapshot.query}")
	private String querySnapshotUri;
	@Value("${spark.http.snapshot.detail.save}")
	private String saveSnapshotDetailUri;
	@Value("${spark.http.snapshot.detail.find}")
	private String findByDetailIdUri;
	@Value("${spark.http.snapshot.detail.findBySnapshot}")
	private String findDetailsBySnapshotIdUri;
	@Value("${spark.http.snapshot.detail.query}")
	private String queryDetailsUri;
	@Value("${spark.http.snapshot.detail.findByCode}")
	private String findByTaskCodeAndStatusUri;
	private SparkHelper helper;

/**
	 * @param bo
	 * @return
	 */
	@Override
	public SnapshotBo saveAndUpdate(@NonNull SnapshotBo bo) {
		return exchange(HttpRequestSpec.Builder.POST()
				.request( bo)
				.httpUri(HttpURISpec.Builder.http()
						.environment( environment)
						.host(buildKey(SPARK_HTTP_HOST, helper.getMasterAppName()), helper.getMasterAppName())
						.path(saveSnapshotUri)
						.build())
				.build(SnapshotBo.class));
	}

	@Override
	public SnapshotBo findById(@Nonnull Long snapshotId) {
		return exchange(HttpRequestSpec.Builder.GET()
				.httpUri(HttpURISpec.Builder.http()
						.environment( environment)
						.host(buildKey(SPARK_HTTP_HOST, helper.getMasterAppName()), helper.getMasterAppName())
						.path(findByIdUri)
						.uriVariable("snapshotId", snapshotId)
						.build())
				.build(SnapshotBo.class));
	}

	@Override
	public SnapshotResponse<SnapshotBo> querySnapshots(@Nonnull SnapshotRequest request) {
		return exchange(HttpRequestSpec.Builder.POST()
				.request( request)
				.httpUri(HttpURISpec.Builder.http()
						.environment( environment)
						.host(buildKey(SPARK_HTTP_HOST, helper.getMasterAppName()), helper.getMasterAppName())
						.path(querySnapshotUri)
						.build())
				.build(ParameterizedTypeReference.forType(SnapshotBo.class)));
	}

	/**
	 * @param taskCode
	 * @return
	 */
	@Override
	public SnapshotResponse<SnapshotDetailBo> findByTaskCode(@Nonnull String taskCode) {
		return exchange(HttpRequestSpec.Builder.GET()
				.httpUri(HttpURISpec.Builder.http()
						.environment( environment)
						.host(buildKey(SPARK_HTTP_HOST, helper.getMasterAppName()), helper.getMasterAppName())
						.path(findByTaskCodeAndStatusUri)
						.uriVariable("taskCode", taskCode)
						.build())
				.build(new ParameterizedTypeReference<SnapshotResponse<SnapshotDetailBo>>(){}));
	}

	/**
	 * @param detailBo
	 * @return
	 */
	@Override
	public SnapshotDetailBo saveAndUpdate(@Nonnull SnapshotDetailBo detailBo) {
		return exchange(HttpRequestSpec.Builder.POST()
				.request( detailBo)
				.httpUri(HttpURISpec.Builder.http()
						.environment( environment)
						.host(buildKey(SPARK_HTTP_HOST, helper.getMasterAppName()), helper.getMasterAppName())
						.path(saveSnapshotDetailUri)
						.build())
				.build(SnapshotDetailBo.class));
	}

	@Override
	public SnapshotDetailBo findByDetailId(@Nonnull Long detailId) {
		return exchange(HttpRequestSpec.Builder.GET()
				.httpUri(HttpURISpec.Builder.http()
						.environment( environment)
						.host(buildKey(SPARK_HTTP_HOST, helper.getMasterAppName()), helper.getMasterAppName())
						.path(findByDetailIdUri)
						.uriVariable("detailId", detailId)
						.build())
				.build(SnapshotDetailBo.class));
	}

	@Override
	public SnapshotResponse<SnapshotDetailBo> findBySnapshotId(@Nonnull Long snapshotId) {
		return exchange(HttpRequestSpec.Builder.GET()
				.httpUri(HttpURISpec.Builder.http()
						.environment(environment)
						.host(buildKey(SPARK_HTTP_HOST, helper.getMasterAppName()), helper.getMasterAppName())
						.path(findDetailsBySnapshotIdUri)
						.uriVariable("snapshotId", snapshotId)
						.build())
				.build(new ParameterizedTypeReference<SnapshotResponse<SnapshotDetailBo> >(){}));
	}

	@Override
	public SnapshotResponse<SnapshotDetailBo> queryDetails(@Nonnull SnapshotRequest request) {
		return exchange(HttpRequestSpec.Builder.POST()
				.request( request)
				.httpUri(HttpURISpec.Builder.http()
						.environment( environment)
						.host(buildKey(SPARK_HTTP_HOST, helper.getMasterAppName()), helper.getMasterAppName())
						.path(queryDetailsUri)
						.build())
				.build(new ParameterizedTypeReference<SnapshotResponse<SnapshotDetailBo>>(){}));
	}

	@Autowired
	public void setHelper(SparkHelper helper) {
		this.helper = helper;
	}
}
