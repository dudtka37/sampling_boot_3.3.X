package com.lge.common.util;

import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.KeyManagementException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.X509Certificate;
import java.util.HashMap;
import java.util.Map;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import javax.net.ssl.SSLContext;

import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.client5.http.ssl.SSLConnectionSocketFactory;
import org.apache.hc.core5.ssl.TrustStrategy;
import org.apache.tomcat.util.codec.binary.Base64;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.lge.common.config.JsonConfig;

@Configuration
public class RestTemplateUtil {

	RestTemplate restTpl = new RestTemplate();
	
	@Autowired
	private JsonConfig jsonConfig;
	
	@Value("${spring.profiles.active}")
    String profile;
	
//	@Value("rest.sigUrl")
//	private String sigUrl;
	
	/**
     * Simple RestTemplate Example(Get)
     * 
     */
    public Map<String, Object> sendGet(String reqUrl, Map<String, Object> paramMap){
		    	
		String body = "";
		HttpHeaders headers = null;
		ResponseEntity<String> rtnObj;
		String serviceCode = "";
		String serviceBody = "";
//		String reqUrl = ""; //imsi var
    	
        Map<String, Object> rtnMap = new HashMap<String, Object>();
        try {
        	headers = new HttpHeaders();
            headers.setContentType(new MediaType("application", "json", Charset.forName("UTF-8")));
            
            if(null != paramMap.get("authorization") && !paramMap.get("authorization").toString().equals(null) && !paramMap.get("authorization").toString().equals("")) {
            	headers.add("Authorization", paramMap.get("authorization").toString());
            	
            	final HttpEntity<String> entity = new HttpEntity<String>(headers);
            	
            	rtnObj = restTpl.exchange(reqUrl, HttpMethod.GET, entity, String.class);
            	
            	serviceCode = rtnObj.getStatusCode().toString().substring(0, 3);
            	serviceBody = rtnObj.getBody();
            }else {
            	rtnObj = restTpl.getForEntity(reqUrl, String.class, paramMap);
            	
            	serviceCode = rtnObj.getStatusCode().toString().substring(0, 3);
            	serviceBody = rtnObj.getBody();
            }
        	
        	rtnMap.put("serviceCode", serviceCode);
        	rtnMap.put("serviceBody", serviceBody);
        	
        }catch(Exception e) {
        	e.printStackTrace();
        }
        return rtnMap;
    }
 
    /**
     * Simple RestTemplate Example(Post) + Headers + Body
     * 
     * @param reqUrl   요청 URL(POST)
     * @param insertId 입력값(ID)
     * @param content  입력값(내용)
     */
    public Map<String, Object> sendPost(String reqUrl, Map<String, Object> paramMap){
    	System.out.println("sendPost");
        String body = "";
        HttpHeaders headers = null;
        HttpEntity entity = null;
        ResponseEntity<String> rtnObj;
        String serviceCode = "";
        String serviceBody = "";
        
        Map<String, Object> rtnMap = new HashMap<String, Object>();
        
        try {
            body = new ObjectMapper().writeValueAsString(paramMap);
            headers = new HttpHeaders();
            headers.setContentType(new MediaType("application", "json", Charset.forName("UTF-8")));
            if(null != paramMap.get("authorization") && !paramMap.get("authorization").toString().equals(null) && !paramMap.get("authorization").toString().equals("")) {
            	headers.add("Authorization", paramMap.get("authorization").toString());
            }
            entity = new HttpEntity<>(body, headers);
            
            rtnObj = restTpl.postForEntity(reqUrl, entity, String.class, paramMap);
            
            serviceCode = rtnObj.getStatusCode().toString().substring(0, 3);
            serviceBody = rtnObj.getBody();
            
            rtnMap.put("serviceCode", serviceCode);
            rtnMap.put("serviceBody", serviceBody);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return rtnMap;
    }
    
    /**
     * Simple RestTemplate Example(Patch) + Headers + Body
     * 
     * @param reqUrl   요청 URL(Patch)
     * @param insertId 입력값(ID)
     * @param content  입력값(내용)
     */
    public Object sendPatch(String reqUrl, Map<String, Object> paramMap){
        String body = "";
        HttpHeaders headers = null;
        HttpEntity entity = null;
        Object rtnObj = null;
//        paramMap.put("authKey"  , "clientAuthKey");
        
        try {
            body = new ObjectMapper().writeValueAsString(paramMap);
            headers = new HttpHeaders();
            headers.setContentType(new MediaType("application", "json", Charset.forName("UTF-8")));
            entity = new HttpEntity<>(body, headers);
            rtnObj = restTpl.patchForObject(reqUrl, entity, Map.class, paramMap);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return rtnObj;
    }
    
    /**
     * Simple RestTemplate Example(Delete) + Headers + Body
     * 
     * @param reqUrl   요청 URL(Patch)
     * @param insertId 입력값(ID)
     * @param content  입력값(내용)
     */
    public void sendDelete(String reqUrl, Map<String, Object> paramMap){
        String body = "";
        HttpHeaders headers = null;
        HttpEntity entity = null;
        Object rtnObj = null;
//        paramMap.put("authKey"  , "clientAuthKey");
        
        try {
            body = new ObjectMapper().writeValueAsString(paramMap);
            headers = new HttpHeaders();
            headers.setContentType(new MediaType("application", "json", Charset.forName("UTF-8")));
            entity = new HttpEntity<>(body, headers);
            restTpl.delete(reqUrl, paramMap);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    /**
     * make signature key
     * @param timestamp
     * @param method
     * @param accessKey
     * @param sig
     * @param serviceId
     * @return
     * @throws UnsupportedEncodingException
     * @throws InvalidKeyException
     * @throws NoSuchAlgorithmException
     */
    public String makeSignature(String timestamp, String method, String accessKey, String secretKey) throws UnsupportedEncodingException, InvalidKeyException, NoSuchAlgorithmException {
		SecretKeySpec signingKey = new SecretKeySpec(secretKey.getBytes("UTF-8"), "HmacSHA1"); 
		Mac mac = Mac.getInstance("HmacSHA1"); 
		mac.init(signingKey);
		
		String message = new StringBuilder()
				.append(accessKey)
				.append("dstlist")
				.append(timestamp) 
				.toString();
		
		byte[] rawHmac = mac.doFinal(message.getBytes("UTF-8")); 
		String encodeBase64String = Base64.encodeBase64String(rawHmac); 
		System.out.println(encodeBase64String);
		return encodeBase64String; 
	}
    
    /**
     * 로컬일 경우 모든 인증서 신뢰
     * @return
     * @throws KeyStoreException
     * @throws NoSuchAlgorithmException
     * @throws KeyManagementException
     */
    @Bean
    HttpClient httpClient() throws KeyManagementException, NoSuchAlgorithmException, KeyStoreException {
		
		TrustStrategy acceptingTrustStrategy = (cert, authType) -> true;
		SSLContext sslContext = SSLContexts.custom().loadTrustMaterial(null, acceptingTrustStrategy).build();
		
		SSLConnectionSocketFactory sslsf = new SSLConnectionSocketFactory(sslContext, NoopHostnameVerifier.INSTANCE);
		
		Registry<ConnectionSocketFactory> socketFactoryRegistry = RegistryBuilder.<ConnectionSocketFactory>create()
			.register("https", sslsf)
			.register("http", new PlainConnectionSocketFactory()).build();
		
		PoolingHttpClientConnectionManager connectionManager = new PoolingHttpClientConnectionManager(socketFactoryRegistry);
		
		HttpClientBuilder httpClientBuilder = HttpClientBuilder.create();
		httpClientBuilder.setConnectionManager(connectionManager);
		return httpClientBuilder.build();
		
	}
	
	@Bean
	HttpComponentsClientHttpRequestFactory factory(HttpClient httpClient) {
		HttpComponentsClientHttpRequestFactory factory = new HttpComponentsClientHttpRequestFactory();
		factory.setConnectTimeout(3000);
		factory.setHttpClient(httpClient);
		
		return factory;
	}

	@Bean
	RestTemplate restTemplate(HttpComponentsClientHttpRequestFactory factory) {
		return new RestTemplate(factory);
	}
    
    public void testRService() {
    	System.out.println("test1111111111111");
    }
}
