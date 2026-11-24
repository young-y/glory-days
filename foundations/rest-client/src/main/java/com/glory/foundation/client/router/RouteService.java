/*
 * Copyright (c) 2025-2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.foundation.client.router;


import jakarta.annotation.Nonnull;

/** the subclass is a route service when routing invoke
 * @author : YY
 * @date : 2025/12/8
 * @descprition :
 *
 */

public interface RouteService<S> {

	S select();

	S select(String targetAppName);

}
