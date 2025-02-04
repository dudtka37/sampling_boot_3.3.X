package com.lge.sampling.service;

import java.util.HashMap;
import java.util.Map;

import com.lge.common.model.RequestModel;

public interface SamplingService {

//	HashMap retrieveSamplingList(Map<String, Object> param);
	
	HashMap retrieveSamplingOne(Map<String, Object> param);

	HashMap retrieveSamplingBigData(Map<String, Object> param);

}
