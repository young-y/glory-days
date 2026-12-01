/*
 * Copyright (c) 2025. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.spark.content.helper;


import com.glory.foundation.client.router.ServiceRouter;
import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * @author : YY
 * @date : 2025/12/8
 * @descprition :
 *
 */
@Component("contentHelper")
public class ContentHelper implements ServiceRouter {
	@Value("${spring.application.name}")
	private String appName;//current app name
	@Value("${spark.content.app-name:}")
	private String contentAppName;

	@Override
	public boolean isRemoter() {
		return appName.equalsIgnoreCase(contentAppName);
	}

	public boolean isCurrentApp(@NonNull String appName){
		return this.appName.equals(appName);
	}

	@Override
	public String targetAppName() {
		return contentAppName;
	}

	@Override
	public String appName() {
		return appName;
	}
}
