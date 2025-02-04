package com.lge.common.config;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.converter.json.Jackson2ObjectMapperBuilder;
import org.springframework.util.ObjectUtils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

@Configuration
public class JsonConfig {
    /**
     * SpringBoot object Mapper TimeStamp 가 React와 연동시 보일러플레이트코드를 작성시킴.
     * 따라서 , 재정의함.
     * <PRE>
     * </PRE>
     * @MethodName  : objectMapper
     * @Author      : Chae Hui Seung
     * @ModifiedDate: 2021.06.20 오후 10:35
     * @returnType  : com.fasterxml.jackson.databind.ObjectMapper
     */
    @Bean("objectMapper")
    public ObjectMapper objectMapper() {

        return Jackson2ObjectMapperBuilder.json()
                .featuresToDisable(SerializationFeature.FAIL_ON_EMPTY_BEANS)
                .featuresToDisable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS)
                .modules(new JavaTimeModule())
                .build();
    }
    
    /**
     * json to map
     * @param obj
     * @return
     */
	public static Map<String, Object> getMapFromJSONObject(JSONObject obj) {
		if (ObjectUtils.isEmpty(obj)) {
			throw new IllegalArgumentException(String.format("BAD REQUEST obj %s", obj));
		}
		try {
			return new ObjectMapper().readValue(obj.toJSONString(), Map.class);
		} catch (Exception e) {
			throw new RuntimeException(e);
		}
	}

    /**
     * jsonArray to ListMap
     * @param jsonArray
     * @return
     */
	public static List<Map<String, Object>> getListMapFromJsonArray(JSONArray jsonArray) {
		if (ObjectUtils.isEmpty(jsonArray)) {
			throw new IllegalArgumentException("jsonArray is null");
		}
		List<Map<String, Object>> list = new ArrayList<>();
		for (Object jsonObject : jsonArray) {
			list.add(getMapFromJSONObject((JSONObject) jsonObject));
		}
		return list;
	}

	
	/**
	 * json parser
	 * @param jsonData
	 * 생각해보기....
	 */
	public Map<String, Object> jsonParsing(String jsonData){

		JSONObject jsonObj = new JSONObject();
		
		Map<String, Object> rmap = new HashMap<String, Object>();
		try {
			JSONParser jsonParser = new JSONParser();
			
			Object obj = jsonParser.parse(jsonData);
			jsonObj = (JSONObject) obj;
			
			JSONArray jsonArr = (JSONArray) jsonObj.get("dstlist");
			
			List<Map<String, Object>> rtnList = this.getListMapFromJsonArray(jsonArr);
			
			rmap.put("rsltData", rtnList);
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		return rmap;
	}
	
	/**
	 * String to Map
	 * @param json
	 * @return map
	 * @throws Exception
	 */
	public static Map<String,Object> convertJSONstringToMap(String json) throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        Map<String, Object> map = new HashMap<String, Object>();
        
        map = mapper.readValue(json, new TypeReference<Map<String, Object>>() {});
        
        return map;
    }
}