/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.magic.resource.service;

import com.glory.magic.domain.plan.MagicPlanBo;
import com.glory.magic.domain.plan.MagicPlanFilterBo;
import com.glory.magic.domain.plan.MagicPlanRuleBo;
import com.glory.magic.resource.domain.bo.MagicQueryRequest;
import com.glory.magic.resource.domain.bo.MagicQueryResponse;
import org.jspecify.annotations.NonNull;

import java.util.List;

/**
 * @author YY
 * @date 2026/9/21
 * @description: TODO
 */
public interface MagicPlanService {
    MagicPlanBo saveAndUpdate(@NonNull MagicPlanBo plan);

    MagicPlanBo findByPlanCode(@NonNull String planCode);

    MagicPlanBo findPlan(@NonNull Long planId);

    void deletePlan(@NonNull Long planId);

    MagicQueryResponse<MagicPlanBo> searchPlans(@NonNull MagicQueryRequest request);

    MagicPlanRuleBo saveAndUpdate(@NonNull MagicPlanRuleBo rule);

    MagicPlanRuleBo findRule(@NonNull Long ruleId);

    List<MagicPlanRuleBo> findRules(@NonNull Long planId);

    void deleteRule(@NonNull Long ruleId);

    MagicQueryResponse<MagicPlanRuleBo> searchRules(@NonNull MagicQueryRequest request);

    MagicPlanFilterBo saveAndUpdate(@NonNull MagicPlanFilterBo filter);

    MagicPlanFilterBo findFilter(@NonNull Long filterId);

    List<MagicPlanFilterBo> findFilters(@NonNull Long planId);

    void deleteFilter(@NonNull Long filterId);

    MagicQueryResponse<MagicPlanFilterBo> searchFilters(@NonNull MagicQueryRequest  request);
}
