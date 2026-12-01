/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.magic.snapshot.service;

import com.glory.magic.domain.snapshot.MagicSnapshotBo;
import org.jspecify.annotations.NonNull;

/**
 * @author YY
 * @date 2026/11/23
 * @description: TODO
 */
public interface CompensateProcessService {
    MagicSnapshotBo process(@NonNull Long listId);
}
