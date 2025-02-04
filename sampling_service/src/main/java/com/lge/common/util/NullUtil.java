package com.lge.common.util;

import java.util.List;
import java.util.Map;

public class NullUtil {

    private NullUtil() {
        /* Do nothing **/
    }

    /**
     * 입력값이 널인지 여부를 검사한다.
     *
     * @param value Object 검사할 Object값
     * @return boolean 입력값이 널인지 여부
     */
    public static boolean isNull(Object value) {
        return value == null;
    }

    /**
     * 입력값이 널인지 여부를 검사한다. 단 기본은 ""과 null을 모두 true로 리턴한다.
     *
     * @param value String 검사할 String값
     * @return boolean 입력값이 널인지 여부
     */
    public static boolean isNone(String value) {
        return value == null || value.length() == 0;
    }

    /**
     * 입력값이 널인지 여부를 검사한다. 단 기본은 ""과 null을 모두 false로 리턴한다.
     *
     * @param value 검사할 String값
     * @return boolean 입력값이 널인지 여부
     */
    public static boolean notNone(String value) {
        return value != null && value.length() > 0;
    }

    /**
     * value(List type)가 널이거나 size()가 0이면 리턴 true 그렇지 않으면 false
     *
     * @param value 검사할 List값
     * @return boolean 입력값이 널인지 여부
     */
    public static boolean isNone(List<?> value) {
        return (value == null || value.size() == 0);
    }

    /**
     * value(Object[] type)가 널이거나 length가 0이면 리턴 true 그렇지 않으면 false
     *
     * @param value 검사할 Object[]값
     * @return boolean 입력값이 널인지 여부
     */
    public static boolean isNone(Object[] value) {
        return (value == null || value.length == 0);
    }

    /**
     * value(Map type)가 널이거나 size()가 0이면 리턴 true 그렇지 않으면 false
     *
     * @param value 검사할 Map값
     * @return boolean 입력값이 널인지 여부
     */
    public static boolean isNone(Map<?, ?> value) {
        return (value == null || value.size() == 0);
    }

    /**
     * original 스트링의 값이 null 또는 "" 일 경우 defaultStr을 return한다.
     *
     * @param originalStr String Original 스트링
     * @param defaultStr String Original 스트링에서 만일 null이 있을 경우 replace될 스트링
     * @return String original 스트링의 값이 null 또는 "" 일 경우 defaultStr을 return
     */
    public static String nvl(String originalStr, String defaultStr) {
        if (originalStr == null || originalStr.length() < 1) return defaultStr;
        return originalStr;
    }

    /**
     * 객체를 String으로 변환함(객체에 toString 메소드가 Override 되어야 함)
     *
     * @param object Object 입력 객체
     * @param defaultValue String Default value if parameter is null
     * @return String 변경된 객체
     */
    public static String nvl(Object object, String defaultValue) {
        if (object == null) { return defaultValue; }
        return nvl(object.toString(), defaultValue);
    }

    /**
     * 객체를 String으로 변환함(객체에 toString 메소드가 Override 되어야 함)
     *
     * @param o Object 입력 객체
     * @return String 변경된 객체
     */
    public static String print(Object o) {
        if (o == null) { return ""; }
        return o.toString();
    }
}