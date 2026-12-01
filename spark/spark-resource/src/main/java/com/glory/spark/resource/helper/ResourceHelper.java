/*
 * Copyright (c) 2025. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.spark.resource.helper;


import com.glory.foundation.client.router.ServiceRouter;
import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * @author : YY
 * @date : 2026/01/9
 * @descprition :
 *
 */
@Component("resourceHelper")
public class ResourceHelper implements ServiceRouter {
	@Value("${spring.application.name}")
	private String appName;//current app name
	@Value("${spark.resource.app-name:}")
	private String resourceAppName;

	public boolean isCurrentApp(@NonNull String routeAppName){
		return appName.equals(routeAppName);
	}

	@Override
	public boolean isRemoter() {
		return resourceAppName.equals(appName);
	}

	@Override
	public String targetAppName() {
		return resourceAppName;
	}

	@Override
	public String appName() {
		return appName;
	}
}
