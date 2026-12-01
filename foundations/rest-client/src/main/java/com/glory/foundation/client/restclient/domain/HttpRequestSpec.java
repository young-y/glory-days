/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.foundation.client.restclient.domain;

import org.jspecify.annotations.NonNull;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.client.ClientHttpRequest;
import org.springframework.web.client.RestClient;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;

/**
 * @author YY
 * @date 2026/11/8
 * @description: TODO
 */
public class HttpRequestSpec<T> {
    private final HttpMethod method;
    private final Object request;
    private final Class<T> resClass;
    private ParameterizedTypeReference<T> resType;
    private Map<String, String> headers=new HashMap<>(8);
    private final Consumer<ClientHttpRequest> httpRequestConsumer;
    private final HttpURISpec uriSpec;
    private final Object apiVersion;

    private HttpRequestSpec( Builder builder, Class<T> resClass) {
        this.resClass = resClass;
        this.method = builder.method;
        this.request = builder.request;
        this.headers = builder.headers;
        this.httpRequestConsumer = builder.httpRequestConsumer;
        this.uriSpec = builder.uriSpec;
        this.apiVersion = builder.apiVersion;
    }
    private HttpRequestSpec( Builder builder, ParameterizedTypeReference<T> resType) {
        this.resType = resType;
        this.resClass = null;
        this.method = builder.method;
        this.request = builder.request;
        this.headers = builder.headers;
        this.httpRequestConsumer = builder.httpRequestConsumer;
        this.uriSpec = builder.uriSpec;
        this.apiVersion = builder.apiVersion;
    }

    public HttpMethod getMethod() {
        return method;
    }

    public Object getRequest() {
        return request;
    }

    public Class<T> getResClass() {
        return resClass;
    }

    public ParameterizedTypeReference<T> getResType() {
        return resType;
    }

    public Map<String, String> getHeaders() {
        return headers;
    }

    public Object getApiVersion() {
        return apiVersion;
    }

    public Consumer<ClientHttpRequest> getHttpRequestConsumer() {
        return httpRequestConsumer;
    }

    public String formatUrl() {
        return uriSpec.formatUrl();
    }

    public RestClient.RequestBodySpec restClient(RestClient restClient) {
        RestClient.RequestBodySpec httpRequest = restClient.method(method)
                .uri(uriSpec.formatUrl())
                .headers(httpHeaders -> headers.forEach(httpHeaders::add))
                .httpRequest(httpRequestConsumer);
        Optional.ofNullable(request).ifPresent(httpRequest::body);
        Optional.ofNullable(apiVersion).ifPresent(httpRequest::apiVersion);
        return httpRequest;
    }

    public static class Builder {
        private HttpMethod method = HttpMethod.POST;
        private Object request;
        private Map<String, String> headers=new HashMap<>(8);
        private Consumer<ClientHttpRequest> httpRequestConsumer=req->{};
        private HttpURISpec uriSpec;
        private Object apiVersion;
        private Builder(HttpMethod method){
            this.method = method;
        }

        public static Builder create(@NonNull String method) {
            return new Builder(HttpMethod.valueOf(method));
        }

        public static Builder GET() {
            return new Builder(HttpMethod.GET);
        }
        public static Builder POST() {
            return new Builder(HttpMethod.POST);
        }

        public static Builder PUT() {
            return new Builder(HttpMethod.PUT);
        }

        public static Builder DELETE() {
            return new Builder(HttpMethod.DELETE);
        }

        public static Builder PATCH() {
            return new Builder(HttpMethod.PATCH);
        }

        public static Builder HEAD() {
            return new Builder(HttpMethod.HEAD);
        }

        public static Builder OPTIONS() {
            return new Builder(HttpMethod.OPTIONS);
        }

        public static Builder TRACE() {
            return new Builder(HttpMethod.TRACE);
        }

        public Builder method(HttpMethod method) {
            this.method = method;
            return this;
        }

        public Builder request(Object request) {
            this.request = request;
            return this;
        }

        public Builder headers(@NonNull Map<String, String> headers) {
            this.headers = headers;
            return this;
        }

        public Builder header(@NonNull String key, @NonNull String value) {
            this.headers.put(key, value);
            return this;
        }

        public Builder apiVersion(@NonNull Object apiVersion){
            this.apiVersion = apiVersion;
            return this;
        }

        public Builder httpUri(@NonNull HttpURISpec uriSpec){
            this.uriSpec = uriSpec;
            return this;
        }

        public Builder clientRequestConsumer(@NonNull Consumer<ClientHttpRequest> httpRequestConsumer) {
            this.httpRequestConsumer = httpRequestConsumer;
            return this;
        }

        public  HttpRequestSpec<Void> build() {
            return new HttpRequestSpec<>( this, Void.class);
        }
        public<T> HttpRequestSpec<T> build(Class<T> resClass) {
            return new HttpRequestSpec<>( this, resClass);
        }
        public<T> HttpRequestSpec<T> build(ParameterizedTypeReference<T> resType) {
            return new HttpRequestSpec<>( this, resType);
        }
    }
}
