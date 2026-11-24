/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.magic.snapshot.service;

import com.glory.magic.domain.snapshot.MagicSnapshotBo;
import com.glory.magic.domain.service.MagicSnapshotListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * @author YY
 * @date 2026/11/23
 * @description: TODO
 */
@Component
public class DefaultMagicSnapshotListener implements MagicSnapshotListener {
    private MagicSnapshotService service;
    @Override
    public void capture(MagicSnapshotBo snapshot) {
        service.save(snapshot);
    }

    @Autowired
    public void setMagicSnapshotService(MagicSnapshotService service) {
        this.service = service;
    }
}
