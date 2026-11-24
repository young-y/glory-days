/*
 * Copyright (c) 2025. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.spark.core.snapshot.service.route.impl;


import com.glory.foundation.client.router.AbstractRouteService;
import com.glory.foundation.client.router.ServiceRouter;
import com.glory.spark.core.snapshot.domain.bo.SnapshotBo;
import com.glory.spark.core.snapshot.domain.bo.SnapshotDetailBo;
import com.glory.spark.core.snapshot.domain.bo.SnapshotItemBo;
import com.glory.spark.core.snapshot.domain.rest.SnapshotRequest;
import com.glory.spark.core.snapshot.domain.rest.SnapshotResponse;
import com.glory.spark.core.snapshot.service.SnapshotService;
import com.glory.spark.core.snapshot.service.route.SnapshotRouteService;
import jakarta.annotation.Nonnull;
import jakarta.annotation.Resource;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Service;

/**
 * @author : YY
 * @date : 2025/11/24
 * @descprition :
 *
 */
@Service
public class SnapshotRouteServiceImpl extends AbstractRouteService<SnapshotService> implements SnapshotRouteService {
	/**
     * @param snapshotId
     * @return
     */
	@Override
	public SnapshotBo findById(@Nonnull Long snapshotId) {
		return select().findById(snapshotId);
	}

	/**
	 * @param bo
	 * @return
	 */
	@Override
	public SnapshotBo saveAndUpdate(@Nonnull SnapshotBo bo) {
		return select().saveAndUpdate(bo);
	}

	/**
	 * @param request
	 * @return
	 */
	@Override
	public SnapshotResponse<SnapshotBo> querySnapshots(@Nonnull SnapshotRequest request) {
		return select().querySnapshots(request);
	}

	/**
	 * @param detailId
	 * @return
	 */
	@Override
	public SnapshotDetailBo findByDetailId(@Nonnull Long detailId) {
		return select().findByDetailId(detailId);
	}

	/**
	 * @param snapshotId
	 * @return
	 */
	@Override
	public SnapshotResponse<SnapshotDetailBo> findBySnapshotId(@Nonnull Long snapshotId) {
		return select().findBySnapshotId(snapshotId);
	}

	/**
	 * @param taskCode
	 * @return
	 */
	@Override
	public SnapshotResponse<SnapshotDetailBo> findByTaskCode(@Nonnull String taskCode) {
		return select().findByTaskCode(taskCode);
	}

	/**
	 * @param detailBo
	 * @return
	 */
	@Override
	public SnapshotDetailBo saveAndUpdate(@Nonnull SnapshotDetailBo detailBo) {
		return select().saveAndUpdate(detailBo);
	}

	/**
	 * @param request
	 * @return
	 */
	@Override
	public SnapshotResponse<SnapshotDetailBo> queryDetails(@Nonnull SnapshotRequest request) {
		return select().queryDetails(request);
	}

	@Override
	@Resource(name = "sparkHelper")
	public void setRouter(ServiceRouter router) {
		this.router = router;
	}
}
