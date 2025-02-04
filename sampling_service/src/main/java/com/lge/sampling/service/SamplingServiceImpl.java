package com.lge.sampling.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lge.common.CommonDao;
import com.lge.common.model.ResponseModel;

@Service
public class SamplingServiceImpl implements SamplingService{

	private String nameSpace = "com.lge.common.sampling.";
//	private HttpServletRequest request;
//	private HttpServletResponse response;
	
//	@Autowired
//	private OraCommonDao oraCommonDao;
	
	@Autowired
	private CommonDao commonDao;
	
//	@Override
//	public ResponseModel retrieveSamplingList(Map<String, Object> param) {
//		// TODO Auto-generated method stub
//		ResponseModel rspMdl = new ResponseModel();
//		
//		try {
//			rspMdl.put("resultList", oraCommonDao.selectList(nameSpace + "retrieveSampling", param));
//		}catch(Exception e) {
//			e.printStackTrace();
//		}
//		return rspMdl;
//	}
	
	@Override
	public ResponseModel retrieveSamplingOne(Map<String, Object> param) {
		// TODO Auto-generated method stub
		ResponseModel rspMdl = new ResponseModel();
		
		try {
			rspMdl.put("result", commonDao.selectList(nameSpace + "retrieveSamplingTablaAll", param));
		}catch(Exception e) {
			e.printStackTrace();
		}
		return rspMdl;
	}
	
	@Override
	public ResponseModel retrieveSamplingBigData(Map<String, Object> param) {
		// TODO Auto-generated method stub
		ResponseModel rspMdl = new ResponseModel();
		
		try {
			rspMdl.put("result", commonDao.selectList(nameSpace + "retrieveSamplingBigData", param));
		}catch(Exception e) {
			e.printStackTrace();
		}
		return rspMdl;
	}
	
	/*@Override
	public ResponseModel insertSamplingData(Map<String, Object> param) {
		ResponseModel rspMdl = new ResponseModel();
		
		try {
			List<Map<String, Object>> reqList = (ArrayList) param.get("listNm");
			for(Map<String, Object> map:reqList) {
				rspMdl.put("result", commonDao.insert(nameSpace + "insertSamplingData", map));
			}
			
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return rspMdl; 
	}*/
	
}