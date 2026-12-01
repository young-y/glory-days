/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.foundation.data.model.resource;

import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 * @author YY
 * @date 2026/11/16
 * @description: TODO
 */
@Component
public class ResourceLoaderRunner implements ApplicationRunner {

    private List<ResourceLoader> resourceLoaders;
    @Override
    public void run(@NonNull ApplicationArguments args) throws Exception {
        Optional.ofNullable(resourceLoaders)
                .ifPresent(loaders->loaders.forEach(ResourceLoader::load));
    }

    @Autowired
    public void setResourceLoaders(List<ResourceLoader> resourceLoaders) {
        this.resourceLoaders = resourceLoaders;
    }
}
