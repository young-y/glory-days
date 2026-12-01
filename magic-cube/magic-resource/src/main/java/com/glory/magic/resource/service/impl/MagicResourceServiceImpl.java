/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.magic.resource.service.impl;

import com.glory.magic.domain.code.MagicCodeBo;
import com.glory.magic.domain.code.MagicCodeItemBo;
import com.glory.magic.domain.plan.MagicPlanBo;
import com.glory.magic.domain.service.MagicResourceService;
import com.glory.magic.resource.service.MagicCodeService;
import com.glory.magic.resource.service.MagicPlanService;
import jakarta.annotation.Resource;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Service;

/**
 * @author YY
 * @date 2026/9/22
 * @description: TODO
 */
@Service
public class MagicResourceServiceImpl implements MagicResourceService {
    private MagicPlanService planService;
    private MagicCodeService codeService;
    @Override
    public MagicPlanBo findPlan(@NonNull String planCode) {
        return planService.findByPlanCode(planCode);
    }

    @Override
    public MagicCodeBo findCode(@NonNull String codeName) {
        return codeService.findCode(codeName);
    }

    @Override
    public MagicCodeItemBo findCodeItem(@NonNull String codeName, @NonNull String itemValue, String itemValue1) {
        return codeService.findCodeItem(codeName, itemValue, itemValue1);
    }

    @Resource
    public void setPlanService(MagicPlanService planService) {
        this.planService = planService;
    }

    @Resource
    public void setCodeService(MagicCodeService codeService) {
        this.codeService = codeService;
    }
}
