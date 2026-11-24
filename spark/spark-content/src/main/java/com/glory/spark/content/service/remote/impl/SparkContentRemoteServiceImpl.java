/*
 * Copyright (c) 2025. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.spark.content.service.remote.impl;


import com.glory.foundation.client.restclient.domain.HttpRequestSpec;
import com.glory.foundation.client.restclient.domain.HttpURISpec;
import com.glory.foundation.client.restclient.service.AbstractRestClientService;
import com.glory.spark.content.domain.bo.*;
import com.glory.spark.content.helper.ContentHelper;
import com.glory.spark.content.service.remote.SparkContentRemoteService;
import com.glory.spark.domain.content.bo.SparkContentBo;
import com.glory.spark.domain.content.bo.SparkContentTrackBo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author : YY
 * @date : 2025/12/8
 * @descprition :
 *
 */
@SuppressWarnings("rawtypes")
@Service
public class SparkContentRemoteServiceImpl extends AbstractRestClientService implements SparkContentRemoteService {
	@Value("${spark.http.content.save}")
	private String saveContent;
	@Value("${spark.http.content.find}")
	private String findContent;
	@Value("${spark.http.content.findByCode}")
	private String findContentByCode;
	@Value("${spark.http.content.findByTask}")
	private String findContentByTask;
	@Value("${spark.http.content.query}")
	private String queryContents;
	@Value("${spark.http.track.save}")
	private String saveTrack;
	@Value("${spark.http.track.find}")
	private String findTrack;
	@Value("${spark.http.track.findByContent}")
	private String findTracksByContent;
	@Value("${spark.http.track.query}")
	private String queryTracks;
	private static  final String SPARK_HTTP_HOST = "spark.http.host.";
	@Autowired
	private ContentHelper helper;

	/**
	 *
	 * @param contentBo
	 * @return
	 */
	@Override
	public SparkContentBo saveAndUpdate(SparkContentBo contentBo) {
		return exchange(HttpRequestSpec.Builder.POST()
				.request(contentBo)
				.httpUri(HttpURISpec.Builder.http()
						.environment( environment)
						.host(buildKey(SPARK_HTTP_HOST, helper.targetAppName()), helper.targetAppName())
						.path(saveContent)
						.build())
				.build(SparkContentBo.class));
	}

	/**
	 * @param listId
	 * @return
	 */
	@Override
	public SparkContentBo findById(Long listId) {
		return exchange(HttpRequestSpec.Builder.GET()
				.httpUri(HttpURISpec.Builder.http()
						.environment( environment)
						.host(buildKey(SPARK_HTTP_HOST, helper.targetAppName()), helper.targetAppName())
						.path(findContent)
						.uriVariable("listId",listId)
						.build())
				.build(SparkContentBo.class));
	}

	/**
	 * @param sparkCode
	 * @return
	 */
	@Override
	public List<SparkContentBo> findBySparkCode(String sparkCode) {
		return exchange(HttpRequestSpec.Builder.GET()
				.httpUri(HttpURISpec.Builder.http()
						.environment( environment)
						.host(buildKey(SPARK_HTTP_HOST, helper.targetAppName()), helper.targetAppName())
						.path(findContentByCode)
						.uriVariable("sparkCode",sparkCode)
						.build())
				.build(new ParameterizedTypeReference<List<SparkContentBo>>(){}));
	}

	/**
	 * @param taskCode
	 * @return
	 */
	@Override
	public List<SparkContentBo> findByTaskCode(String taskCode) {
		return exchange(HttpRequestSpec.Builder.GET()
				.httpUri(HttpURISpec.Builder.http()
						.environment( environment)
						.host(buildKey(SPARK_HTTP_HOST, helper.targetAppName()), helper.targetAppName())
						.path(findContentByTask)
						.uriVariable("taskCode",taskCode)
						.build())
				.build(new ParameterizedTypeReference<List<SparkContentBo>>(){}));
	}

	/**
	 * @param request
	 * @return
	 */
	@Override
	public SparkContentResponse<SparkContentBo> queryContents(SparkContentRequest request) {
		return exchange(HttpRequestSpec.Builder.POST()
				.request(request)
				.httpUri(HttpURISpec.Builder.http()
						.environment( environment)
						.host(buildKey(SPARK_HTTP_HOST, helper.targetAppName()), helper.targetAppName())
						.path(queryContents)
						.build())
				.build(new ParameterizedTypeReference<SparkContentResponse<SparkContentBo>>(){}));
	}

	/**
	 * @param trackBo
	 * @return
	 */
	@Override
	public SparkContentTrackBo saveAndUpdate(SparkContentTrackBo trackBo) {
		return exchange(HttpRequestSpec.Builder.POST()
				.request(trackBo)
				.httpUri(HttpURISpec.Builder.http()
						.environment( environment)
						.host(buildKey(SPARK_HTTP_HOST, helper.targetAppName()), helper.targetAppName())
						.path(saveTrack)
						.build())
				.build(SparkContentTrackBo.class));
	}

	/**
	 * @param trackId
	 * @return
	 */
	@Override
	public SparkContentTrackBo findByTrackId(Long trackId) {
		return exchange(HttpRequestSpec.Builder.GET()
				.httpUri(HttpURISpec.Builder.http()
						.environment( environment)
						.host(buildKey(SPARK_HTTP_HOST, helper.targetAppName()), helper.targetAppName())
						.path(findTrack)
						.uriVariable("trackId",trackId)
						.build())
				.build(SparkContentTrackBo.class));
	}

	/**
	 * @param contentId
	 * @return
	 */
	@Override
	public List<SparkContentTrackBo> findByContentId(Long contentId) {
		return exchange(HttpRequestSpec.Builder.GET()
				.httpUri(HttpURISpec.Builder.http()
						.environment( environment)
						.host(buildKey(SPARK_HTTP_HOST, helper.targetAppName()), helper.targetAppName())
						.path(findTracksByContent)
						.uriVariable("contentId",contentId)
						.build())
				.build(new ParameterizedTypeReference<List<SparkContentTrackBo>>(){}));
	}

	/**
	 * @param request
	 * @return
	 */
	@Override
	public SparkContentResponse<SparkContentTrackBo> queryTracks(SparkContentRequest request) {
		return exchange(HttpRequestSpec.Builder.POST()
				.request( request)
				.httpUri(HttpURISpec.Builder.http()
						.environment( environment)
						.host(buildKey(SPARK_HTTP_HOST, helper.targetAppName()), helper.targetAppName())
						.path(queryTracks)
						.build())
				.build(new ParameterizedTypeReference<SparkContentResponse<SparkContentTrackBo>>(){}));
	}
}
