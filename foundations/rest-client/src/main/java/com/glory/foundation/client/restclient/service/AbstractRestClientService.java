/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.foundation.client.restclient.service;

import com.glory.foundation.client.restclient.domain.HttpRequestSpec;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StopWatch;
import org.springframework.util.StringUtils;
import org.springframework.web.client.RestClient;

/**
 * @author YY
 * @date 2026/11/6
 * @description: TODO
 */
public class AbstractRestClientService implements RestClientService {

    protected RestClient restClient;
    protected Environment environment;

    @Override
    public <T> ResponseEntity<T> exchangeEntity(HttpRequestSpec<T> spec) {
        StopWatch watch = new StopWatch();
        watch.start();
        ResponseEntity<T> entity;
        if (spec.getResClass() != null){
            entity = spec.restClient(restClient).retrieve().toEntity(spec.getResClass());
        }else {
            entity = spec.restClient(restClient).retrieve().toEntity(spec.getResType());
        }
        watch.stop();
        return entity;
    }

    protected   String buildKey(String prefix,String name){
        if (StringUtils.hasLength(prefix)){
            if (!prefix.endsWith(".")){
                prefix = prefix+".";
            }
            return prefix+name;
        }
        return name;
    }

    @Resource(name = "restClient")
    public void setRestClient(RestClient restClient) {
        this.restClient = restClient;
    }


    @Autowired
    public void setEnvironment(Environment environment) {
        this.environment = environment;
    }
}
