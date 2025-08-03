
  package com.pass.AuthService.Service;
  
  import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import
  org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import
  org.springframework.stereotype.Service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
  
  @Service
  public class EmailService {

  @Autowired
  private JavaMailSender emailSender;//we need javaemailsender dependency to use email sending
  //why JavaMailSender? - interface in Spring Framework is a crucial abstraction for sending emails, particularly when dealing with more complex email features beyond simple text messages.
  public void sendemail(String useremail, String subject, String content) throws MessagingException {
  
  MimeMessage message = emailSender.createMimeMessage();//This is a core class from the JavaMail API, representing a MIME-compliant email message. It allows for the construction of complex email messages including various parts like plain text, HTML content, attachments, and inline elements
 MimeMessageHelper helper = new MimeMessageHelper(message,true);// simplifies the creation and population of MimeMessage objects. The raw JavaMail API for building MimeMessage can be verbose and complex, especially when handling multipart messages (e.g., combining text and attachments). MimeMessageHelper shields developers from this complexity by providing convenient methods for setting recipients, subject, text content (plain or HTML), adding attachments, and managing character encoding.
  helper.setTo(useremail);
  helper.setSubject(subject);
  helper.setText(content,true);
  // Embed image after setting text- because 
  ClassPathResource image = new ClassPathResource("static/veremail.png");
  helper.addInline("veremail", image);
  emailSender.send(message);
  // why we use the above "Because email clients (like Gmail, Outlook) can’t access Spring Boot server or local files (like localhost, or src/main/resources/...).
// By embedding the image with addInline(...), the image is sent along with the email — making it visible instantly without needing a URL.""
  }
  
  
  }
 
