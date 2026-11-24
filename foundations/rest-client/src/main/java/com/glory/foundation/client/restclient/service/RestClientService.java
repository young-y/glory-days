/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.foundation.client.restclient.service;

import com.glory.foundation.client.restclient.domain.HttpRequestSpec;
import org.springframework.http.ResponseEntity;

/**
 * @author YY
 * @date 2026/11/9
 * @description: TODO
 */
public interface RestClientService {
    default <T> T exchange(HttpRequestSpec<T> spec){
        return exchangeEntity(spec).getBody();
    }

    <T> ResponseEntity<T> exchangeEntity(HttpRequestSpec<T> spec);
}
