/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.magic.domain.utils;

import com.glory.magic.domain.node.PathKey;
import com.glory.magic.domain.plan.MagicPlanRuleBo;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 *
 */
public final class StringHelper {
    private static boolean isMatch(final String regex, final String orginal) {
        if (orginal == null || orginal.trim().equals("")) {
            return false;
        }
        final Pattern pattern = Pattern.compile(regex);
        final Matcher isNum = pattern.matcher(orginal);
        return isNum.matches();
    }

    /**
     * 正整数
     *
     * @param orginal
     * @return
     */
    public static boolean isPositiveInteger(final String orginal) {
        return isMatch("^\\+{0,1}[1-9]\\d*", orginal);
    }

    /**
     * 负整数
     *
     * @param orginal
     * @return
     */
    public static boolean isNegativeInteger(final String orginal) {
        return isMatch("^-[1-9]\\d*", orginal);
    }

    /**
     * 整 数
     *
     * @param orginal
     * @return
     */
    public static boolean isWholeNumber(final String orginal) {
        return isMatch("[+-]{0,1}0", orginal) || isPositiveInteger(orginal) || isNegativeInteger(orginal);
    }

    /**
     * 正浮点
     *
     * @param orginal
     * @return
     */
    public static boolean isPositiveDecimal(final String orginal) {
        return isMatch("\\+{0,1}[0]\\.[1-9]*|\\+{0,1}[1-9]\\d*\\.\\d*", orginal);
    }

    /**
     * 负浮点
     *
     * @param orginal
     * @return
     */
    public static boolean isNegativeDecimal(final String orginal) {
        return isMatch("^-[0]\\.[1-9]*|^-[1-9]\\d*\\.\\d*", orginal);
    }

    /**
     * 浮点
     *
     * @param orginal
     * @return
     */
    public static boolean isDecimal(final String orginal) {
        return isMatch("[-+]{0,1}\\d+\\.\\d*|[-+]{0,1}\\d*\\.\\d+", orginal);
    }

    /**
     * 实数，
     *
     * @param orginal
     * @return
     */
    public static boolean isRealNumber(final String orginal) {
        return isWholeNumber(orginal) || isDecimal(orginal);
    }

    /**
     * 字符串转换为Int或是double
     *
     * @param value
     * @return
     */
    public static Number stringToNumber(final String value) {
        if (isRealNumber(value)) {
            if (isWholeNumber(value)) {
                return Integer.parseInt(value);
            }
            return Double.parseDouble(value);
        }
        return null;
    }

    public static String firstUpperCase(final String string) {
        if (string == null || string.trim().length()<1) {
            return string;
        }
        final char[] ch = string.toCharArray();
        if (ch[0] >= 'a' && ch[0] <= 'z') {
            ch[0] = (char) (ch[0] - 32);
        }
        return new String(ch);
    }

    public static  String lowersCase(String string){
        if (string == null || string.trim().length()<1) {
            return string;
        }
        final char[] ch = string.toCharArray();
        List<Character> chs = new ArrayList<>();
        for (int i = 0; i < ch.length; i++) {
            if (ch[i] >= 'A' && ch[i] <= 'Z') {
                ch[i] = (char) (ch[i] + 32);
                if (i>0){
                    chs.add('_');
                }
                chs.add(ch[i]);
            }else{
                chs.add(ch[i]);
            }
        }
        Character[] cs = chs.toArray(new Character[0]);
        char[] chars = new char[cs.length];
        for (int i = 0; i < cs.length; i++) {
            chars[i] = cs[i].charValue();
        }
        return new String(chars);
    }


    /**
     *
     * @param input contain '-*' or end with '#*' or equals '*'
     * @return regular string
     */
    public static String replaceRegular(String input){
        if (org.springframework.util.StringUtils.hasLength(input)){
            if (input.contains("-*")){
                input = input.replace("-*", "-\\d+");
            }
            if (input.endsWith("#*")){
                input = input.replace("#*", "#\\w+");
            }
            if (input.equals("*")){
                input = "\\w+";
            }
        }
        return input;
    }
    static Pattern pattern = Pattern.compile("(?<=\\$\\{).*?(?=})");
    public static String dynamicRuleOutput(String output, MagicPlanRuleBo ruleBo, Map<String,Object> map){
        Matcher matcher = pattern.matcher(output);
        if (matcher.find()){
            String var = matcher.group();
            String attrKey = ruleBo.getString(var+"Key");
            if (null != attrKey){//obtain condition key of node
                Object o = map.get(attrKey);
                if (null !=o){//replace new name
                    String newKey = ruleBo.getString(var +"_"+ o);
                    if (org.springframework.util.StringUtils.hasLength(newKey)){
                        return output.replace("${"+var+"}",newKey);
                    }
                }
            }
        }
        return output;
    }

    public static String replaceLastSection( String str,String newSection){
        if(!org.springframework.util.StringUtils.hasLength(newSection)){
            return str;
        }
        if (str.endsWith(newSection)){
            return str;
        }
        if (str.contains(PathKey.GAP_SEPARATOR)){//if contains # separator ,replace the last section
            str = str.substring(0,str.lastIndexOf(PathKey.GAP_SEPARATOR));
            str = str+PathKey.GAP_SEPARATOR+newSection;
        }else {
            str = newSection;
        }
        return str;
    }
}
