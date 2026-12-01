/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.foundation.client.restclient.domain;

import org.jspecify.annotations.NonNull;
import org.springframework.core.env.Environment;
import org.springframework.util.Assert;
import org.springframework.util.StringUtils;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * @author YY
 * @date 2026/11/8
 * @description: TODO
 */
public class HttpURISpec {
    private final String schema;
    private final String host;
    private final Integer port;
    private final String path;
    private Map<String, Object> uriVariables = new LinkedHashMap<>(8);

    private HttpURISpec(Builder builder) {
        this.schema = builder.schema;
        this.host = builder.host.contains("//")? builder.host.split("//")[1]: builder.host;
        this.port = builder.port;
        this.path = builder.path;
        this.uriVariables = builder.uriVariables;
    }

    public String formatUrl() {
        Assert.notNull(path, "path can't be null.");
        UriComponentsBuilder builder = UriComponentsBuilder.newInstance();
        Optional.ofNullable(schema).ifPresent(builder::scheme);
        Optional.ofNullable(host).ifPresent(builder::host);
        Optional.ofNullable(port).ifPresent(builder::port);
        builder.path(path);
        Optional.ofNullable(uriVariables).ifPresent(builder::uriVariables);
        return builder.build().toUriString();
    }

    @NonNull
    public String getSchema() {
        return schema;
    }

    @NonNull
    public String getHost() {
        return host;
    }

    @NonNull
    public Integer getPort() {
        return port;
    }

    @NonNull
    public String getPath() {
        return path;
    }

    public static class Builder {
        private Environment environment;
        private String schema = "http";
        private String host;
        private Integer port;
        private String path;
        private Map<String, Object> uriVariables = new LinkedHashMap<>(8);
        private Builder() {
        }

        public static Builder instance() {
            return new Builder();
        }
        public static Builder http() {
            return new Builder().schema("http");
        }

        public static Builder https() {
            return new Builder().schema("https");
        }

        public Builder environment(Environment environment) {
            this.environment = environment;
            return this;
        }

        public Builder schema(String schema) {
            this.schema = schema;
            return this;
        }

        public Builder schema(@NonNull String schemaKey, String defaultSchema) {
            Assert.notNull(environment, "environment can't be null.");
            this.schema = Objects.requireNonNull(environment.getProperty(schemaKey, defaultSchema));
            return this;
        }

        public Builder host(@NonNull String host) {
            this.host = host;
            return this;
        }

        public Builder host(@NonNull String hostKey, String defaultHost) {
            Assert.notNull(environment, "environment can't be null.");
            this.host = Objects.requireNonNull(environment.getProperty(hostKey, defaultHost));
            return this;
        }


        public Builder port(@NonNull Integer port) {
            this.port = port;
            return this;
        }

        public Builder port(@NonNull String portKey, Integer defaultPort) {
            Assert.notNull(environment, "environment can't be null.");
            this.port = Objects.requireNonNull(environment.getProperty(portKey, Integer.class, defaultPort));
            return this;
        }

        public Builder path(@NonNull String path) {
            this.path = path;
            return this;
        }
        public Builder path(@NonNull String pathKey, String defaultPath) {
            Assert.notNull(environment, "environment can't be null.");
            this.path = Objects.requireNonNull(environment.getProperty(pathKey, defaultPath));
            return this;
        }

        public Builder uriVariables(@NonNull Map<String, Object> uriVariables) {
            this.uriVariables = uriVariables;
            return this;
        }

        public Builder uriVariable(@NonNull String key,@NonNull Object value) {
            this.uriVariables.put(key, value);
            return this;
        }

        public HttpURISpec build() {
            return new HttpURISpec(this);
        }
    }
}
