/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.foundation.data.model.resource;

import com.glory.foundation.basic.formater.FormatHelper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.DefaultResourceLoader;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.ResourcePatternUtils;

import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.util.ArrayList;
import java.util.List;

/**
 * @author YY
 * @date 2026/11/16
 * @description: TODO
 */
public abstract class JsonResourceLoader<T> implements ResourceLoader{
    protected final Logger logger = LoggerFactory.getLogger(getClass());

    @Override
    public void load() {
        handleResources(loadResource());
    }

    @SuppressWarnings("unchecked")
    protected Class<T> getActualType() {
        ParameterizedType type = (ParameterizedType) getClass().getGenericSuperclass();
        return (Class<T>) type.getActualTypeArguments()[0];
    }

    protected void handleResources(List<T> resources){
        resources.forEach(this::handleResource);
    }
    protected void handleResource(T resource){

    }

    /**
     * Get resource path, default format is classpath:resource/resource.json
     * @return String
     */
    protected abstract String getResourcePath();

    /**
     * Include multiple modules in one resource,if true,will load resource as list
     * @return boolean
     */
    protected boolean multiple() {
        return false;
    }

    protected List<T> loadResource()  {
        String resourcePath = getResourcePath() ;
        if (!resourcePath.startsWith("classpath:")){
            resourcePath = "classpath:"+resourcePath;
        }
        List<T> list = new ArrayList<>();
        try {
            Resource[] resources = ResourcePatternUtils.getResourcePatternResolver(new DefaultResourceLoader()).getResources(resourcePath);
            for (Resource r : resources) {
                if (multiple()) {
                    list.addAll(FormatHelper.fromResourceList(r,getActualType()));
                }else {
                    list.add(FormatHelper.fromResource(r,getActualType()));
                }
            }
        } catch (IOException e) {
            logger.debug(">>load resource{} exception", resourcePath, e);
            logger.info(">>load resource{} fail", resourcePath);
        }
        return list;
    }

}
