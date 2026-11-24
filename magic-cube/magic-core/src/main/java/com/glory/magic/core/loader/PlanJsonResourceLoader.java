/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.magic.core.loader;

import com.glory.foundation.data.model.resource.JsonResourceLoader;
import com.glory.magic.domain.plan.MagicPlanBo;
import com.glory.magic.core.helper.MagicExplorer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 * @author YY
 * @date 2026/9/21
 * @description: TODO
 */
@Component
public class PlanJsonResourceLoader extends JsonResourceLoader<MagicPlanBo> {

    @Value("${magic.resource.plan.path:classpath:/magic/plan/*.json}")
    private String resourcePath;
    @Autowired
    private MagicExplorer magicExplorer;
    @Override
    protected void handleResources(List<MagicPlanBo> resources) {
        Optional.ofNullable(resources).ifPresent(magicExplorer::registerPlans);
    }

    protected String getResourcePath(){
        return resourcePath;
    }

}
