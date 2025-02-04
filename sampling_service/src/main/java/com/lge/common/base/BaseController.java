package com.lge.common.base;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

import org.apache.commons.logging.Log;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;

import com.lge.common.builder.CommonResponseEntity;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@ControllerAdvice
public class BaseController  {
	
//	private static final Log logger = LogFactory.getLog(this.class);

	private final String DATE_KEY = HttpHeaders.DATE;
	private final String ACCEPT_KEY = HttpHeaders.ACCEPT;
	private final String ACCEPT_VAL = MediaType.APPLICATION_JSON_VALUE;
	private final String ACCEPT_CHARSET_KEY = HttpHeaders.ACCEPT_CHARSET;
	private final String ACCEPT_CHARSET_VAL = "UTF-8";
	private final String CONTENTS_TYPE_KEY = HttpHeaders.CONTENT_TYPE;
	private final String CONTENTS_TYPE_VAL = "application/json";
	//private final String AUTHORIZATION_KEY = HttpHeaders.AUTHORIZATION;
	//private final String CORRELATION_ID_KEY = "X-Correlation-Id";
	//private final String SIF_SYSTEM_ID_KEY = "sifSystemId";
	//private final String X_FORWARDED_FOR = "X-Forwarded-For";

	/**
	 * 공통 반환 되는 Header 설정
	 * @return HttpHeaders
	 */
	private  HttpHeaders makeHeaders(){

		HttpHeaders headers = new HttpHeaders();

		DateTimeFormatter formatter = DateTimeFormatter.RFC_1123_DATE_TIME.withZone(ZoneId.systemDefault());
		headers.add(DATE_KEY, formatter.format(ZonedDateTime.now()));
		headers.add(ACCEPT_KEY, ACCEPT_VAL);
		headers.add(ACCEPT_CHARSET_KEY, ACCEPT_CHARSET_VAL);
		headers.add(CONTENTS_TYPE_KEY, CONTENTS_TYPE_VAL);
		headers.add("Access-Control-Allow-Credentials", "true");
		headers.add("Access-Control-Allow-Methods",  "GET, POST, OPTIONS, HEAD");
		headers.add("Access-Control-Allow-Headers",  "Charset, Content-Type, X-Requested-With, Accept, actorLanguage");
		headers.add("Access-Control-Expose-Headers", "Authorization");
		headers.add("Cache-Control","no-cache, no-store,  max-age=0,must-revalidate");
		headers.add("Pragma", "no-cache");
		// Expires
		return headers;
	}


	/**
	 * 공통 반환 ResponseEntity (에러코드가 있는경우)
	 * @param errorCode 에러코드
	 * @return CommonResponseEntity
	 */
	private CommonResponseEntity makeResponseData(String errorCode){
		return CommonResponseEntity.builder()
				.code(errorCode)
				.message(errorCode.startsWith("-") ? "SERVER_ERROR":"success")
				.Data(null)
				.status(200)
				.build();

	}

	/**
	 * 공통 반환 ResponseEntity (에러코드, 결과 Map)
	 * @param errorCode 에러코드
	 * @param result 결과 Map
	 * @return CommonResponseEntity
	 */
	private CommonResponseEntity makeResponseData(String errorCode, Object result){
		return CommonResponseEntity.builder()
				.code(errorCode)
				.message(errorCode.startsWith("-")?  "SERVER_ERROR":"success")
				.Data(result)
				.status(200)
				.build();

	}

	/**
	 * 공통 반환 ResponseEntity (에러코드, 결과 Map, 에러메세지)
	 * @param errorCode 에러코드
	 * @param result 결과 Map
	 * @param exMessage 에러 메세지
	 * @return CommonResponseEntity
	 */
	private CommonResponseEntity makeResponseData(String errorCode, Object result, String exMessage){
		return CommonResponseEntity.builder()
				.code(errorCode)
				.message(errorCode.startsWith("-")? exMessage:"success")
				.Data(result)
				.status(200)
				.build();

	}

	/**
	 * 공통 반환 ResponseEntity (결과 Map, 에러여부, 에러메세지)
	 * @param result 결과 Map
	 * @param isError 에러여부
	 * @param exMessage 에러메세지
	 * @return CommonResponseEntity
	 */
	private CommonResponseEntity makeResponseData(Object result, Boolean isError, String exMessage){

		return CommonResponseEntity.builder()
				.code(isError? "-999": "0")
				.message(isError? exMessage:"success")
				.Data(result)
				.status(200)
				.build();

	}

	/**
	 * 공통 반환 ResponseEntity (결과 Map, 에러여부)
	 * @param result 결과 Map
	 * @param isError 에러여부
	 * @return CommonResponseEntity
	 */
	private CommonResponseEntity makeResponseData(Object result, Boolean isError){

		return CommonResponseEntity.builder()
				.code(isError? "-999": "0")
				.message(isError? "SERVER_ERROR": "success")
				.Data(result)
				.status(200)
				.build();

	}

	/**
	 * 공통 반환 ResponseEntity (Header 정보, 결과 Map)
	 * @param header Header 정보
	 * @param body 결과 Map
	 * @return ResponseEntity
	 */
	protected  ResponseEntity successResponseEntityWithServerMessage(HttpHeaders header, Object body){
		try {
			return ResponseEntity.ok().headers(header).body(makeResponseData(body, false));
		} catch(Exception ex) {
			//return new ResponseEntity<>(makeResponseData(body, true, ex.getMessage().toString() ), HttpStatus.INTERNAL_SERVER_ERROR);
			return new ResponseEntity<>(makeResponseData(body, true, "" ), HttpStatus.INTERNAL_SERVER_ERROR);

		}
	}

	/**
	 * 공통 반환 ResponseEntity (결과 Map)
	 * @param body 결과 Map
	 * @return ResponseEntity
	 */
	protected ResponseEntity successResponseEntityWithServerMessage(Object body){
		try {
			return ResponseEntity.ok().headers(makeHeaders()).body(makeResponseData(body, false));
		} catch(Exception ex) {
			//return new ResponseEntity<>(makeResponseData(body, true, ex.getMessage()), HttpStatus.INTERNAL_SERVER_ERROR);
			return new ResponseEntity<>(makeResponseData(body, true, ""), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	/**
	 * 공통 반환 ResponseEntity (Header 정보, 결과 Map)
	 * @param header Header 정보
	 * @param body 결과 Map
	 * @return ResponseEntity
	 */
	protected  ResponseEntity successResponseEntity(HttpHeaders header, Object body){
		try {
			return ResponseEntity.ok().headers(header).body(makeResponseData(body, false));
		} catch(Exception ex) {
			return new ResponseEntity<>(makeResponseData(body, true), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	protected  ResponseEntity successResponseEntity(Object body){
		try {
			return ResponseEntity.ok().headers(makeHeaders()).body(makeResponseData(body, false));

		} catch(Exception ex) {

			return new ResponseEntity<>(makeResponseData(body, true), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}


	/**
	 * 로그인 체크
	 * @return ResponseEntity
	 */
	protected  ResponseEntity errorBeforeLogin(){
		return ResponseEntity.ok().headers(makeHeaders()).body(makeResponseData("-9998"));
	}

	/**
	 * 로그인 만료 정보
	 * @return ResponseEntity
	 */
	protected  ResponseEntity errorNotLogin(){
		return ResponseEntity.ok().headers(makeHeaders()).body(makeResponseData("-9999"));
	}

	/**
	 * 공통 반환 ResponseEntity (Header 정보, 결과 Map)
	 * @param errorCode 에러코드
	 * @return ResponseEntity
	 */
	protected  ResponseEntity errorResponseEntity(String errorCode){

		//return new ResponseEntity<>(makeResponseData(errorCode), HttpStatus.INTERNAL_SERVER_ERROR);
		ResponseEntity r = ResponseEntity.ok().headers(makeHeaders()).body(makeResponseData((Object) null, true, errorCode));
		return r;
		//return ResponseEntity.ok().headers(makeHeaders()).body(makeResponseData((Object) null, true, errorCode));

	}

	/**
	 * 공통 반환 ResponseEntity (에러코드, 결과 Map)
	 * @param errorCode 에러코드
	 * @param result 결과 Map
	 * @return ResponseEntity
	 */
	protected  ResponseEntity errorResponseEntity(String errorCode, Object result) {
		return new ResponseEntity<>(makeResponseData(errorCode, result), HttpStatus.INTERNAL_SERVER_ERROR);
	}

	/**
	 * 공통 반환 ResponseEntity (에러코드, 결과 Map, 에러 메세지)
	 * @param errorCode 에러코드
	 * @param result 결과 Map
	 * @param exMessage 에러 메세지
	 * @return ResponseEntity
	 */
	protected  ResponseEntity errorResponseEntity(String errorCode, Object result, String exMessage){
		return new ResponseEntity<>(makeResponseData(errorCode, result, exMessage), HttpStatus.INTERNAL_SERVER_ERROR);
	}
}
