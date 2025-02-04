package com.lge.common.builder;


import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder
@Getter
@Setter
public class CommonResponseEntity {
	private String code;
    private String message;
    private Object Data;
    private Object resultCode;
    private int status;
}
