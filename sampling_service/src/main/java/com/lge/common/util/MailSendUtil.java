package com.lge.common.util;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

import com.lge.common.handler.MailHandler;

import jakarta.mail.MessagingException;

@Component
public class MailSendUtil {

	@Autowired(required=false)
	JavaMailSender javaMailSender;

	@Autowired
	private ApplicationContext applicationContext;

	/**
	 * {
	 * 	"sender" : "sender"
	 * , "toList" : "toList(seperator is comma(,))"
	 * , "ccList" : "ccList(seperator is comma(,))"
	 * , "bccList" : "bccList(seperator is comma(,))"
	 * , "subject" : "subject"
	 * , "content" : "content"
	 * , "fileList" : [
	 * 					{
	 * 						"serverPath" : "serverPath"
	 * 						, "serverFileName" : "serverFileName"
	 * 						, "fileName" : "fileName"
	 * 					}
	 * 					, {
	 * 						...
	 * 					}
	 * 				]
	 * }
	 * @param param
	 * @throws Exception
	 */
	/*
	public void sendMail(Map<String, Object> param) throws BusinessException,MessagingException, IOException {
		MimeMessagePreparator preparator = new MimeMessagePreparator() {
			@Override
			public void prepare(MimeMessage mimeMessage) throws Exception {
				final MimeMessageHelper message = new MimeMessageHelper(mimeMessage,true,"UTF-8");
				if(null != param.get("sender") && !(String.valueOf(param.get("sender")).equals(""))) {
					System.out.println(String.valueOf(param.get("sender")));
					message.setFrom(String.valueOf(param.get("sender")).toString());
				}

				if(null != param.get("toList")) {
					String[] toList = String.valueOf(param.get("toList")).trim().split(",");
					message.setTo(toList);
				}

				if(null != param.get("ccList")) {
					String[] ccList = String.valueOf(param.get("ccList")).trim().split(",");
					message.setCc(ccList);
				}

				if(null != param.get("bccList")) {
					String[] bccList = String.valueOf(param.get("bccList")).trim().split(",");
					message.setBcc(bccList);
				}

				if(null != param.get("subject") && !(String.valueOf(param.get("subject")).equals(""))) {
					message.setSubject(String.valueOf(param.get("subject")));
				}

				if(null != param.get("content") && !(String.valueOf(param.get("content")).equals(""))) {
					message.setText(String.valueOf(param.get("content")));
				}

				if(null != param.get("fileList")) {
					List<Map<String, Object>> fileList = (List<Map<String, Object>>) param.get("fileList");
					for(Map<String, Object> fileData:fileList) {
						File file = new File(String.valueOf(fileData.get("serverPath"))+ "/" + String.valueOf(fileData.get("serverFileName")));
						message.addAttachment(String.valueOf(fileData.get("fileName")), file);
					}
				}
			}
		};
		javaMailSender.send(preparator);
	}*/

	public void sendMail(Map<String, Object> param) throws MessagingException, IOException {
		System.out.println("mail send test");
		System.out.println(param);
		MailHandler mailHandler = new MailHandler(javaMailSender);

		if(null != param.get("sender") && !(String.valueOf(param.get("sender")).equals(""))) {
			mailHandler.setFrom(String.valueOf(param.get("sender")).toString());
		}

		if(null != param.get("toList")) {
			String[] toList = String.valueOf(param.get("toList")).trim().split(",");
			mailHandler.setTo(toList);
		}

		if(null != param.get("ccList")) {
			String[] ccList = String.valueOf(param.get("ccList")).trim().split(",");
			mailHandler.setCc(ccList);
		}

		if(null != param.get("bccList")) {
			String[] bccList = String.valueOf(param.get("bccList")).trim().split(",");
			mailHandler.setBcc(bccList);
		}

		if(null != param.get("subject") && !(String.valueOf(param.get("subject")).equals(""))) {
			mailHandler.setSubject(String.valueOf(param.get("subject")));
		}

		if(null != param.get("content") && !(String.valueOf(param.get("content")).equals(""))) {
			//일반 text 내용
			mailHandler.setText(String.valueOf(param.get("content")), true);

			//only template
//			File file = ResourceUtils.getFile("classpath:mail-templates/afterProjectEnd.html");
//			mailHandler.setText(String.valueOf(file.toPath()));
//			mailHandler.setText("src/main/resources/mail-templates/afterProjectEnd.html");

			//template data binding
			//Map<String, Object> templateContent = new HashMap<String, Object>();
			//templateContent.put("mailMsg", "test");
			//mailHandler.setText("afterProjectEnd", templateContent);
		}

		if(null != param.get("fileList")) {
			List<Map<String, Object>> fileList = (List<Map<String, Object>>) param.get("fileList");
			for(Map<String, Object> fileData:fileList) {
				String file = String.valueOf(fileData.get("serverPath"))+ "/" + String.valueOf(fileData.get("serverFileName"));
				mailHandler.setAttach(String.valueOf(fileData.get("fileName")), file);
			}
		}

		mailHandler.send();
	}
}
