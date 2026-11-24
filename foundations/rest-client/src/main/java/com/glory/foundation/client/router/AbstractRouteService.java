/*
 * Copyright (c) 2025-2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.foundation.client.router;


import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.function.Predicate;

/** when invoke at distribute and center mode,need routed local and remote service
 * @author : YY
 * @date : 2025/12/4
 * @descprition :
 *
 */

public abstract class AbstractRouteService<S> implements RouteService<S>{

	protected ServiceRouter router;

	protected List<S> services;

	public S select() {
		return select(router.targetAppName());
	}

	@Override
	public S select(String targetAppName) {
		return services.stream().filter(router.isCurrentApp(targetAppName)?localPredicate():remotePredicate()).findFirst().orElseThrow();
	}

	protected Predicate<S> localPredicate() {
		return s -> s instanceof LocalService;
	}

	protected Predicate<S> remotePredicate() {
		return s -> s instanceof RemoteService;
	}

	@Autowired
	public void setServices(List<S> services) {
		this.services = services;
	}


	public abstract void setRouter(ServiceRouter router) ;
}
