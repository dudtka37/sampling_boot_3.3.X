package com.lge.common.util;

import java.util.HashMap;

import com.google.common.base.CaseFormat;

public class CommonMap extends HashMap<String, Object> {
    /**
     * Mybatis 반환에 사용되는 map
     * @param key 키
     * @param value  값
     * @return camel rule 키값 변경한 Map
     */
    public Object put(String key, Object value) {
        return super.put(CaseFormat.UPPER_UNDERSCORE.to(CaseFormat.LOWER_CAMEL, key), value);
    }
}
