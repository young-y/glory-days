/*
 * Copyright (c) 2025. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.spark.core.annotation;



import org.jspecify.annotations.NonNull;

import java.lang.reflect.Method;

/**
 * @author : YY
 * @date : 2025/11/26
 * @descprition :
 *
 */

@FunctionalInterface
public interface SparkCondition {
	boolean match(@NonNull Method method, Object[] argus);

	class Impl implements SparkCondition{

		/**
		 * @param argus
		 * @return
		 */
		@Override
		public boolean match(@NonNull Method method, Object[] argus) {
			return true;
		}
	}
}
