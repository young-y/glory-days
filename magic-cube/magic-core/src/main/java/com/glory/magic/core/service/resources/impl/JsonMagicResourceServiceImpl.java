/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.magic.core.service.resources.impl;

import com.glory.magic.core.helper.MagicExplorer;
import com.glory.magic.domain.code.MagicCodeBo;
import com.glory.magic.domain.code.MagicCodeItemBo;
import com.glory.magic.domain.plan.MagicPlanBo;
import com.glory.magic.domain.service.MagicResourceService;
import jakarta.annotation.Resource;
import org.jspecify.annotations.NonNull;

/**
 * @author YY
 * @date 2026/9/22
 * @description: TODO
 */
public class JsonMagicResourceServiceImpl implements MagicResourceService {
    private MagicExplorer explorer;
    @Override
    public MagicPlanBo findPlan(@NonNull String planCode) {
        return explorer.findPlan(planCode);
    }

    @Override
    public MagicCodeBo findCode(@NonNull String codeName) {
        return explorer.findCode(codeName);
    }

    @Override
    public MagicCodeItemBo findCodeItem(@NonNull String codeName, @NonNull String itemValue, String itemValue1) {
        return explorer.findCodeItem(codeName, itemValue, itemValue1);
    }

    @Resource
    public void setExplorer(MagicExplorer explorer) {
        this.explorer = explorer;
    }
}
