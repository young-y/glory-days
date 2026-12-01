/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.magic.core.service.impl;

import com.glory.foundation.basic.formater.FormatHelper;
import com.glory.magic.core.service.MagicService;
import com.glory.magic.domain.snapshot.MagicSnapshotBo;
import com.glory.magic.core.domain.magic.MagicRequest;
import com.glory.magic.domain.service.MagicCompensateService;
import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

/**
 * @author YY
 * @date 2026/11/23
 * @description: TODO
 */
@Service
public class MagicCompensateServiceImpl implements MagicCompensateService {
    private MagicService service;
    @Override
    public void process(@NonNull MagicSnapshotBo snapshot) {
        String requestContent = snapshot.getRequestContent();
        if (StringUtils.hasLength(requestContent)){
            MagicRequest<?> request = FormatHelper.fromJson(requestContent, MagicRequest.class);
            request.setSnapshot( snapshot);
            service.execute(request);
        }
    }

    @Autowired
    public void setService(MagicService service) {
        this.service = service;
    }
}
