/*
 * Copyright (c) 2025. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.spark.core.snapshot.service;


import com.glory.spark.core.snapshot.domain.bo.SnapshotBo;
import com.glory.spark.core.snapshot.domain.bo.SnapshotDetailBo;
import com.glory.spark.core.snapshot.domain.rest.SnapshotRequest;
import com.glory.spark.core.snapshot.domain.rest.SnapshotResponse;
import org.jspecify.annotations.NonNull;

/**
 * @author : YY
 * @date : 2025/11/17
 * @descprition :
 *
 */

public interface SnapshotService {

	SnapshotBo findById(@NonNull Long snapshotId);

	SnapshotBo saveAndUpdate(@NonNull SnapshotBo bo);

	SnapshotResponse<SnapshotBo> querySnapshots(@NonNull SnapshotRequest request);

	SnapshotDetailBo findByDetailId(@NonNull Long detailId);

	SnapshotResponse<SnapshotDetailBo> findBySnapshotId(@NonNull Long snapshotId);

	SnapshotResponse<SnapshotDetailBo> findByTaskCode(@NonNull String taskCode);

	SnapshotDetailBo saveAndUpdate(@NonNull SnapshotDetailBo detailBo);

	SnapshotResponse<SnapshotDetailBo> queryDetails(@NonNull SnapshotRequest request);

}
