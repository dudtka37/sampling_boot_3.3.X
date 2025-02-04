package com.lge.sampling.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.lge.common.annotation.CustomArgResolver;
import com.lge.common.base.BaseController;
import com.lge.sampling.service.SamplingService;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;

@Tag(name = "Sampling Controller", description = "Sample 코드 API입니다.")
@RestController
@RequiredArgsConstructor
public class SamplingController extends BaseController{
	
	@Value("${file.upload.path}")
    private String FILE_UPLOAD_PATH;
	
	@Autowired(required=false)
	private SamplingService samplingService;
	
//	/**
//	 * 리스트 조회
//	 * @param request
//	 * @param param
//	 * @return
//	 * @throws Exception
//	 */
//	@RequestMapping(value = "/sampling/testListApi", method ={RequestMethod.POST, RequestMethod.GET}, produces = "application/json; charset=UTF-8")
//	public ResponseEntity retrieveSamplingList(HttpServletRequest request, @CustomArgResolver Map<String, Object> param) throws Exception{
//		return  successResponseEntity(samplingService.retrieveSamplingList(param)) ;
//	}

	/**
	 * 단건 조회
	 * @param request
	 * @param param
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/sampling/testOneApi", method = RequestMethod.POST, produces = "application/json; charset=UTF-8")
	public ResponseEntity retrieveSamplingOne(HttpServletRequest request, @RequestBody Map<String, Object> param) throws Exception{

		return successResponseEntity(samplingService.retrieveSamplingOne(param));
	}
	
	/**
	 * 단건 조회
	 * @param request
	 * @param param
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/sampling/testOneApi", method = RequestMethod.GET, produces = "application/json; charset=UTF-8")
	public ResponseEntity retrieveSamplingOneGet(HttpServletRequest request, @RequestParam String testParam) throws Exception{
		System.out.println("controller");
		Map<String, Object> rtnMap = new HashMap<String, Object>();
		rtnMap.put("result", testParam);
		
		return successResponseEntity(rtnMap);
	}
}
