package com.spring.service;

import java.util.Properties;

import javax.mail.Authenticator;
import javax.mail.Message;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

/**
 * Sends HTML e-mails (OTP / password reset) over SMTP.
 * Credentials are read from configuration (environment variables), never hard-coded.
 */
@Service
public class ForgotPasswordAdminService {

	private static final Logger log = LoggerFactory.getLogger(ForgotPasswordAdminService.class);

	@Value("${app.mail.host:smtp.gmail.com}")
	private String host;

	@Value("${app.mail.port:465}")
	private String port;

	@Value("${app.mail.username:}")
	private String username;

	@Value("${app.mail.password:}")
	private String password;

	public boolean sendEmail(String subject, String message, String to) {
		Properties properties = new Properties();
		properties.put("mail.smtp.host", host);
		properties.put("mail.smtp.port", port);
		properties.put("mail.smtp.ssl.enable", "true");
		properties.put("mail.smtp.auth", "true");

		Session session = Session.getInstance(properties, new Authenticator() {
			@Override
			protected PasswordAuthentication getPasswordAuthentication() {
				return new PasswordAuthentication(username, password);
			}
		});

		try {
			MimeMessage mail = new MimeMessage(session);
			mail.setFrom(username);
			mail.setRecipient(Message.RecipientType.TO, new InternetAddress(to));
			mail.setSubject(subject);
			mail.setContent(message, "text/html");
			Transport.send(mail);
			log.info("E-mail sent to {}", to);
			return true;
		} catch (Exception e) {
			log.error("Failed to send e-mail to {}", to, e);
			return false;
		}
	}
}
