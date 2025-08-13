package com.lms.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class MailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendAccountCreationEmail(String Email, String userName) {
		SimpleMailMessage message = new SimpleMailMessage();
		message.setTo(Email);
		message.setSubject("Your account has been created");
		message.setText(
				"Hi " + userName + ",\n\nYour account has been successfully created.");

//		mailSender.send(message);
	}
    public void sendAccountLoginEmail(String Email, String userName) {
		SimpleMailMessage message = new SimpleMailMessage();
		message.setTo(Email);
		message.setSubject("Welcome to Our Application!");
		message.setText("Hi " + userName + ",\n\nYour account has been LoggedIn.");

//		mailSender.send(message);
	}
    public void sendMail(String to, String subject, String body) {
      SimpleMailMessage message = new SimpleMailMessage();
      message.setTo(to);
      message.setSubject(subject);
      message.setText(body);
//      mailSender.send(message);
  }
}
