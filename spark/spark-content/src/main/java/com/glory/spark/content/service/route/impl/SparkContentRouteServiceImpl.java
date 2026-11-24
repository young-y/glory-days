/*
 * Copyright (c) 2025. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.spark.content.service.route.impl;


import com.glory.foundation.client.router.AbstractRouteService;
import com.glory.foundation.client.router.ServiceRouter;
import com.glory.spark.content.domain.bo.*;
import com.glory.spark.content.helper.ContentHelper;
import com.glory.spark.content.service.SparkContentService;
import com.glory.spark.content.service.route.SparkContentRouteService;
import com.glory.spark.domain.content.bo.SparkContentBo;
import com.glory.spark.domain.content.bo.SparkContentTrackBo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author : YY
 * @date : 2025/12/8
 * @descprition :
 *
 */
@Service
public class SparkContentRouteServiceImpl extends AbstractRouteService<SparkContentService> implements SparkContentRouteService {
	private ContentHelper helper;

	/**
	 * @param contentBo
	 * @return
	 */
	@Override
	public SparkContentBo saveAndUpdate(SparkContentBo contentBo) {
		return select().saveAndUpdate(contentBo);
	}

	/**
	 * @param listId
	 * @return
	 */
	@Override
	public SparkContentBo findById(Long listId) {
		return select().findById(listId);
	}

	/**
     * @param sparkCode
     * @return
     */
	@Override
	public List<SparkContentBo> findBySparkCode(String sparkCode) {
		return select().findBySparkCode(sparkCode);
	}

	/**
	 * @param taskCode
	 * @return
	 */
	@Override
	public List<SparkContentBo> findByTaskCode(String taskCode) {
		return select().findByTaskCode(taskCode);
	}

	/**
	 * @param request
	 * @return
	 */
	@Override
	public SparkContentResponse<SparkContentBo> queryContents(SparkContentRequest request) {
		return select().queryContents(request);
	}

	/**
	 * @param trackBo
	 * @return
	 */
	@Override
	public SparkContentTrackBo saveAndUpdate(SparkContentTrackBo trackBo) {
		return select().saveAndUpdate(trackBo);
	}

	/**
	 * @param trackId
	 * @return
	 */
	@Override
	public SparkContentTrackBo findByTrackId(Long trackId) {
		return select().findByTrackId(trackId);
	}

	/**
	 * @param contentId
	 * @return
	 */
	@Override
	public List<SparkContentTrackBo> findByContentId(Long contentId) {
		return select().findByContentId(contentId);
	}

	/**
	 * @param request
	 * @return
	 */
	@Override
	public SparkContentResponse<SparkContentTrackBo> queryTracks(SparkContentRequest request) {
		return select().queryTracks(request);
	}

	@Override
	@Resource(name = "contentHelper")
	public void setRouter(ServiceRouter router) {
		this.router = router;
	}
}
