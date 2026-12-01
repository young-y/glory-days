/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.magic.domain.service;

import com.glory.magic.domain.code.MagicCodeBo;
import com.glory.magic.domain.code.MagicCodeItemBo;
import com.glory.magic.domain.plan.MagicPlanBo;
import org.jspecify.annotations.NonNull;

/**
 * @author YY
 * @date 2026/9/22
 * @description: TODO
 */
public interface MagicResourceService {

   MagicPlanBo findPlan(@NonNull String planCode);

    MagicCodeBo findCode(@NonNull String codeName);

    default MagicCodeItemBo findCodeItem(@NonNull String codeName, @NonNull String itemValue){
        return findCodeItem(codeName, itemValue, null);
    }

    MagicCodeItemBo findCodeItem(@NonNull String codeName, @NonNull String itemValue, String itemValue1);
}
