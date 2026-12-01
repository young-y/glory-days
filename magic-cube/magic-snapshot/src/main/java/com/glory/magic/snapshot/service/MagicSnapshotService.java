/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.magic.snapshot.service;

import com.glory.magic.domain.snapshot.MagicSnapshotBo;
import com.glory.magic.snapshot.domain.bo.MagicSnapshotRequest;
import com.glory.magic.snapshot.domain.bo.MagicSnapshotResponse;
import org.jspecify.annotations.NonNull;

import java.util.List;

/**
 * @author YY
 * @date 2026/11/23
 * @description: TODO
 */
public interface MagicSnapshotService {

    MagicSnapshotBo find(@NonNull Long listId);

    List<MagicSnapshotBo> findByPlanCode(@NonNull String planCode);

    List<MagicSnapshotBo> findByPlanId(@NonNull Long planId);

    MagicSnapshotBo save(@NonNull MagicSnapshotBo magicSnapshotBo);

    MagicSnapshotResponse<MagicSnapshotBo> query(@NonNull MagicSnapshotRequest request);

}
