/*
 * Copyright (c) 2025. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.foundation.client;

import com.glory.foundation.basic.context.ScopedContext;
import com.glory.foundation.client.mocker.ClientMocker;
import com.glory.foundation.client.service.enricher.AuthentificationEnricher;
import com.glory.foundation.client.service.enricher.AuthorizationSupplier;
import com.glory.foundation.client.service.enricher.HttpRequestEnricher;
import com.glory.foundation.client.service.wrapper.AuthentificationWrapper;
import com.glory.foundation.client.service.wrapper.HttpRequestWrapper;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.client.ClientHttpRequestInitializer;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.ApiVersionInserter;
import org.springframework.web.client.RestClient;

import java.time.Duration;
import java.util.Optional;

/**
 * @author : YY
 * @date : 2025/11/21
 * @descprition :
 *
 */
@ComponentScan
@Configuration
public class ClientConfiguration {

	@Value("${glory.restclient.api.version.header:X-Glory-API-Version}")
	private String apiVersionHeader ;
	@Value("${glory.restclient.connecttimeout:2}")
	private long connectTimeout = 2;
	@Value("${glory.restclient.readtimeout:5}")
	private long readTimeout = 5;
	@Bean
	@ConditionalOnMissingBean
	public ClientMocker clientMocker() {

		return new ClientMocker() {
			@Override
			public <T> T mock(Object[] argus, Class<T> responseType) {
				return BeanUtils.instantiateClass(responseType);
			}
		};
	}

	@Bean
	@Deprecated(since = "SpringBoot 4.2.0")
	public HttpRequestEnricher httpRequestEnricher() {
		return new AuthentificationEnricher();
	}

	@Bean
	@ConditionalOnMissingBean
	@Deprecated(since = "SpringBoot 4.2.0")
	public AuthorizationSupplier authorizationSupplier() {
		return new AuthorizationSupplier() {
			@Override
			public <T, S> AuthentificationWrapper apply(HttpRequestWrapper<T, S> wrapper) {
				return wrapper.getAuthentification();
			}
		};
	}

	@Bean
	@ConditionalOnMissingBean
	public ClientHttpRequestInterceptor clientHttpRequestInterceptor() {
		return (request, body, execution) -> {
			if (!request.getHeaders().containsHeader(HttpHeaders.AUTHORIZATION)){
				Optional.ofNullable(ScopedContext.getAuthorization())
						.ifPresent(auth -> request.getHeaders().setBearerAuth(auth));
			}
			return execution.execute(request, body);
		};
	}

	@Bean
	@ConditionalOnMissingBean
	public ClientHttpRequestInitializer clientHttpRequestInitializer() {
		return request -> {
//           request.getHeaders().setBearerAuth(AppContext.getAuthorization());
		};
	}

	@Bean
	public RestClient restClient(RestClient.Builder  builder, ClientHttpRequestInterceptor clientHttpRequestInterceptor, ClientHttpRequestInitializer clientHttpRequestInitializer) {
		SimpleClientHttpRequestFactory httpClient = new SimpleClientHttpRequestFactory();
		httpClient.setReadTimeout(Duration.ofSeconds(readTimeout));
		httpClient.setConnectTimeout(Duration.ofSeconds(connectTimeout));
		builder.requestFactory(httpClient);
		builder.defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE);
		builder.requestInterceptor(clientHttpRequestInterceptor);
		builder.requestInitializer(clientHttpRequestInitializer);
		builder.apiVersionInserter(ApiVersionInserter.useHeader(apiVersionHeader));
		return builder.build();
	}
}
