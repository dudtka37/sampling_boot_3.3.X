package com.lge.common.util;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;

import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class FileUtils {
	
	@Value("${spring.profiles.active}")
	private String profile;
	
	@Value("${spring.file.path}")
	private static String filePath;


	public static Map<String, Object> makeZipFileFromFileList(HttpServletRequest req, Map<String, Object> params, List zipFileInfoList, List fileInfoList, String FILE_UPLOAD_PATH) throws Exception {

		Map<String, Object> returnMap = new HashMap<>();
		if (fileInfoList != null && fileInfoList.size() > 0) {

			Date today = new Date();
			SimpleDateFormat sdfyear = new SimpleDateFormat("yyyy");
			SimpleDateFormat sdfmonth = new SimpleDateFormat("MM");
			SimpleDateFormat sdfDay = new SimpleDateFormat("dd");
			String newFileName = UUID.randomUUID().toString();
			String savedSubPath = sdfyear.format(today) + sdfmonth.format(today) + sdfDay.format(today);

			File chekExistsFile = null;
			FileOutputStream fos =null;
			ZipOutputStream zipOS = null;

			try {
				returnMap.put("filePath", savedSubPath);
				returnMap.put("serverFileName", newFileName + ".zip");

				String savePath = FILE_UPLOAD_PATH + File.separator + savedSubPath;

				File filePath = new File(savePath);
				if (!filePath.exists()) filePath.mkdirs();


				zipOS = new ZipOutputStream(new FileOutputStream(savePath + File.separator + newFileName + ".zip"));
				byte[] buffer = new byte[1024];
				FileInputStream in = null;

				//fos = new FileOutputStream(savePath + File.separator + newFileName + ".zip");
				//zipOS = new ZipOutputStream(fos);


				for (int i = 0; i < fileInfoList.size(); i++) {

					Map<String, Object> p = (Map<String, Object>) fileInfoList.get(i);

					if (p.get("seq").toString().equalsIgnoreCase("0")){
						chekExistsFile = new File(FILE_UPLOAD_PATH + File.separator + p.get("filePath").toString() + File.separator + p.get("serverFileName").toString());
						if (chekExistsFile.exists()) {
							chekExistsFile.delete();
						}
					}

					else{
						String subFilePath = FILE_UPLOAD_PATH + File.separator + p.get("filePath").toString() + File.separator + p.get("serverFileName").toString();


						File subFile = new File(subFilePath);
						if (subFile.exists()) {
							FileInputStream subFileinputstream = new FileInputStream(subFile);


							ZipEntry zipSubEntry = new ZipEntry(p.get("displayFileName").toString());

							zipOS.putNextEntry(zipSubEntry);

							byte[] bytes = new byte[1024];

							int length;

							while ((length = subFileinputstream.read(bytes)) >= 0) {

								zipOS.write(bytes, 0, length);

							}
							subFileinputstream.close();
							zipOS.closeEntry();


						}
					}
				}

			}
			catch (FileNotFoundException ex) {
				System.out.println(ex.getMessage());
			} catch (IOException ex) {
				System.out.println(ex.getMessage());
			}
			finally {
				chekExistsFile = null;
				if (zipOS != null) {
					zipOS.close();
				}
				if (fos!=null) {
					fos.close();
				}

				zipOS = null;
				fos = null;
			}

		}

		return returnMap;
	}
	private  void writeToZipFile(FileInputStream fis , ZipEntry zipEntry, ZipOutputStream zipStream) throws FileNotFoundException, IOException{


	}


	/**
	 * list 형식으로 정보 return
	 * @param mpRequest
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> uploadFile(MultipartHttpServletRequest mpRequest) throws Exception{
		
		Iterator<String> iterator = mpRequest.getFileNames();
		
		MultipartFile multipartFile = null;
		String originalFileName = null;
		String originalFileExtension = null;
		String storedFileName = null;
		
		List<Map<String, Object>> list = new ArrayList<Map<String,Object>>();
		Map<String, Object> listMap = null;
		Map<String, Object> rtnMap = new HashMap<String, Object>();
		
		File file = new File(filePath);
		if(file.exists() == false) {
			file.mkdirs();
		}
		
		while(iterator.hasNext()) {
			multipartFile = mpRequest.getFile(iterator.next());
			if(multipartFile.isEmpty() == false) {
				originalFileName = multipartFile.getOriginalFilename();
				originalFileExtension = originalFileName.substring(originalFileName.lastIndexOf("."));
				storedFileName = getRandomString() + originalFileExtension;
				
				file = new File(filePath + storedFileName);
				
				multipartFile.transferTo(file);
				listMap = new HashMap<String, Object>();
				listMap.put("ORG_FILE_NAME", originalFileName);
				listMap.put("STORED_FILE_NAME", storedFileName);
				listMap.put("FILE_SIZE", multipartFile.getSize());
				listMap.put("FILE_PATH", filePath);
				
				Map<String, Object> fileMap = new HashMap<String, Object>();
				fileMap.put("file_path", filePath);
				fileMap.put("org_file_name", originalFileName);
				fileMap.put("stored_file_name", storedFileName);
				
//				fileService.instFileDetailData(fileMap); //파일정보 저장
				
				list.add(listMap);
				
				
			}
		}
		rtnMap.put("fileList", list);
		return rtnMap;
	}
	
	public static String getRandomString() {
		return UUID.randomUUID().toString().replaceAll("-", "");
	}
	
	/**
	 * 
	 * @param request
	 * @param response
	 * @param paramMap
	 */
	public void downloadFile(HttpServletRequest request, HttpServletResponse response, Map<String, Object> paramMap){
	    String path = filePath;
	    String name = (String)paramMap.get("name");
		
	    File file = new File(path);
	    
	    FileInputStream fileInputStream = null;
	    ServletOutputStream servletOutputStream = null;
	 
	    try{
	        String downName = null;
	        String browser = request.getHeader("User-Agent");
	        //파일 인코딩
	        if(browser.contains("MSIE") || browser.contains("Trident") || browser.contains("Chrome")){//브라우저 확인 파일명 encode
	            downName = URLEncoder.encode(name,"UTF-8").replaceAll("\\+", "%20");
	        }else{
	            downName = new String(name.getBytes("UTF-8"), "ISO-8859-1");
	        }
	        
	        response.setHeader("Content-Disposition","attachment;filename=\"" + downName+"\"");             
	        response.setContentType("application/octer-stream");
	        response.setHeader("Content-Transfer-Encoding", "binary;");
	 
	        fileInputStream = new FileInputStream(file);
	        servletOutputStream = response.getOutputStream();
	 
	        byte b [] = new byte[1024];
	        int data = 0;
	 
	        while((data=(fileInputStream.read(b, 0, b.length))) != -1){
	            servletOutputStream.write(b, 0, data);
	        }
	 
	        servletOutputStream.flush();//출력
	        
	    }catch (Exception e) {
	        e.printStackTrace();
	    }finally{
	        if(servletOutputStream!=null){
	            try{
	                servletOutputStream.close();
	            }catch (IOException e){
	                e.printStackTrace();
	            }
	        }
	        if(fileInputStream!=null){
	            try{
	                fileInputStream.close();
	            }catch (IOException e){
	                e.printStackTrace();
	            }
	        }
	    }
	}
}

