/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.magic.resource.service;

import com.glory.magic.domain.code.MagicCodeBo;
import com.glory.magic.domain.code.MagicCodeItemBo;
import com.glory.magic.resource.domain.bo.MagicQueryRequest;
import com.glory.magic.resource.domain.bo.MagicQueryResponse;
import org.jspecify.annotations.NonNull;
import org.springframework.cache.annotation.Cacheable;

import java.util.List;

/**
 * @author YY
 * @date 2026/9/21
 * @description: TODO
 */
public interface MagicCodeService {

    MagicCodeBo saveAndUpdate(@NonNull MagicCodeBo bo);

    void deleteCode(@NonNull Long listId);
    void deleteCodeByPlanId(@NonNull Long planId);

    MagicCodeBo findCode(@NonNull Long codeId);

    MagicCodeBo findCode(@NonNull String codeName);

    List<MagicCodeBo> findCodeByPlanId(@NonNull Long planId);

    MagicQueryResponse<MagicCodeBo> codeQuery(@NonNull MagicQueryRequest request);

    MagicCodeItemBo saveAndUpdate(@NonNull MagicCodeItemBo bo);

    void deleteCodeItem(@NonNull Long listId);

    MagicCodeItemBo findCodeItem(@NonNull Long codeItemId);

    @Cacheable(value = "magicCodeItem", key = "#p0+':'+#p1+")
    default MagicCodeItemBo findCodeItem(@NonNull String codeName, @NonNull String itemValue){
        return findCodeItem(codeName, itemValue, null);
    }
    MagicCodeItemBo findCodeItem(@NonNull String codeName, @NonNull String itemValue, String itemValue1);

    MagicQueryResponse<MagicCodeItemBo> codeItemQuery(@NonNull MagicQueryRequest request);
    List<MagicCodeItemBo> findCodeItemByCodeId(@NonNull Long codeId);

    MagicCodeBo bindCodeForPlan(@NonNull Long codeId, @NonNull Long planId);
}
