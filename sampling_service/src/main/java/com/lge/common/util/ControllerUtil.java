package com.lge.common.util;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;

import com.lge.common.builder.CommonResponseEntity;

import jakarta.servlet.http.HttpServletRequest;

@ControllerAdvice
public class ControllerUtil {
	
	private CommonResponseEntity makeResponseData() {
		return CommonResponseEntity.builder()
				.code("999")
                .message("not response data")
                .Data(null)
                .resultCode(null)
                .status(200)
                .build();
	}
	
	private CommonResponseEntity makeResponseData(String errorCode) {
		return CommonResponseEntity.builder()
				.code(errorCode)
                .message(errorCode)
                .Data(null)
                .resultCode(null)
                .status(200)
                .build();
	}
	
	private CommonResponseEntity makeResponseData(String errorCode, String message) {
		return CommonResponseEntity.builder()
				.code(errorCode)
                .message(message)
                .Data(null)
                .resultCode(null)
                .status(200)
                .build();
	}
	
	private CommonResponseEntity makeResponseData(Map<String, Object> param) {
		return CommonResponseEntity.builder()
				.code("200")
                .message(null == param?"data is null":"success")
                .Data(param)
                .resultCode(null)
                .status(200)
                .build();
	}
	
	private CommonResponseEntity makeResponseData(String errorCode, Map<String, Object> param, String message) {
		return CommonResponseEntity.builder()
				.code(errorCode)
                .message(message)
                .Data(param)
                .resultCode(null)
                .status(200)
                .build();
	}
	
	private CommonResponseEntity makeResponseData(HttpStatus status) {
		return CommonResponseEntity.builder()
				.code("999")
                .message("error")
                .Data(status)
                .resultCode(null)
                .status(500)
                .build();
	}
	
	
	public void retrieveStart() {
        //responseDataVO = new ResponseDataVO();
    }
    public <T> T retrieveStart(T t) {
        //responseDataVO = new ResponseDataVO();
        return t;
    }
    public void retrieveEnd() {
    }

    public <T> T retrieveEnd(T t) {
        return t;
    }
    
    public <T> ResponseEntity retrieveEnd(HttpServletRequest request) {
    	try {
    		System.out.println("response ok");
    		return ResponseEntity.ok(makeResponseData());
    	}catch(Exception e) {
    		return ResponseEntity.ok(makeResponseData(HttpStatus.INTERNAL_SERVER_ERROR));
    	}
    }
    
    public <T> ResponseEntity retrieveEnd(HttpServletRequest request, Map<String, Object> map) {
    	try {
    		System.out.println("response ok");
    		return ResponseEntity.ok(makeResponseData(map));
    	}catch(Exception e) {
    		return ResponseEntity.ok(makeResponseData(HttpStatus.INTERNAL_SERVER_ERROR));
    	}
    }
    
    public <T> ResponseEntity retrieveEnd(HttpServletRequest request, Map<String, Object> map, String errorCode, String message) {
    	try {
    		System.out.println("response ok");
    		return ResponseEntity.ok(makeResponseData(errorCode, map, message));
    	}catch(Exception e) {
    		return ResponseEntity.ok(makeResponseData(HttpStatus.INTERNAL_SERVER_ERROR));
    	}
    }
    
    public <T> ResponseEntity retrieveEnd(String errorCode, String message) {
    	try {
    		System.out.println("response ok");
    		return ResponseEntity.ok(makeResponseData(errorCode, message));
    	}catch(Exception e) {
    		return ResponseEntity.ok(makeResponseData(HttpStatus.INTERNAL_SERVER_ERROR));
    	}
    }

    public void saveStart() {
    }
    public <T> T saveStart(T t) {
        //responseDataVO = new ResponseDataVO();
        return t;
    }
    public void saveEnd() {
    }
    public <T> T saveEnd(T t) {
        return t;
    }
}
