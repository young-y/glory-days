/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.foun.app.log4j2;

import com.glory.foundation.basic.desensitize.DesensitizeHelper;
import org.apache.logging.log4j.core.LogEvent;
import org.apache.logging.log4j.core.config.plugins.Plugin;
import org.apache.logging.log4j.core.pattern.ConverterKeys;
import org.apache.logging.log4j.core.pattern.LogEventPatternConverter;
import org.apache.logging.log4j.core.pattern.PatternConverter;
import org.apache.logging.log4j.message.Message;
import org.apache.logging.log4j.util.PerformanceSensitive;
import org.apache.logging.log4j.util.StringBuilderFormattable;
import org.slf4j.helpers.MessageFormatter;

import java.util.Arrays;

/**
 * @author YY
 * @date 2026/11/30
 * @description: TODO
 */
@Plugin(name = "MagicMessagePatternConverter", category = PatternConverter.CATEGORY)
@ConverterKeys({"mg", "dmg"})
@PerformanceSensitive("allocation")
public class GloryMessagePatternConverter extends LogEventPatternConverter {
    /**
     * Constructs an instance of LoggingEventPatternConverter.
     *
     * @param name  name of converter.
     * @param style CSS style for output.
     */
    protected GloryMessagePatternConverter(String name, String style) {
        super(name, style);
    }

    public static GloryMessagePatternConverter newInstance(String[] options) {
        return new GloryMessagePatternConverter("mg", null);
    }

    @Override
    public void format(LogEvent event, StringBuilder toAppendTo) {
        final Message msg = event.getMessage();
        if (null != msg){
            Object[] parameters = msg.getParameters();
            if (parameters != null && parameters.length > 0){
                Object[] array = Arrays.stream(parameters).map(DesensitizeHelper::desensitizeToJson).toArray();
                toAppendTo.append(MessageFormatter.arrayFormat(msg.getFormat(), array).getMessage());

            }else {
                if (msg instanceof StringBuilderFormattable) {
                    ((StringBuilderFormattable) msg).formatTo(toAppendTo);
                } else {
                    toAppendTo.append(msg.getFormattedMessage());
                }
            }
        }
    }
}
