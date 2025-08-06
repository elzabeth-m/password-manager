package com.pass.AuthService.Service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.pass.AuthService.Entity.User;
import com.pass.AuthService.Repository.UserRepo;

@Service
public class UserService {
    @Autowired
	private UserRepo userRepo;//why making private
	//this method fetch each inputs one by one from user inputs and save them 
    @Autowired
    private JwtService jwtService;
    @Autowired
    private EmailService emailService;
    @Autowired
    private PasswordEncoder passwordEncoder;
	public User saveUser(User user) {
		User users=new User();//why we use user as object
		users.setFirstName(user.getFirstName());
		users.setMiddleName(user.getMiddleName());
		users.setLastName(user.getLastName());
		users.setEmail(user.getEmail());
		users.setPassword(passwordEncoder.encode(user.getPassword()));
		users.setEmailVerification(false);
		users.setVerificationToken(jwtService.generateToken(user.getEmail()));
		sendEmail(users);
		return userRepo.save(users);
				//how to save in repository all information of registred user
	}
	// to send email the email sending we need the email itself to send to it , and the subject and content of the email
	//so in send email method we pass for javaemailsender this attributes , the email to send the subject and the content 
	private void sendEmail(User users) {
		try {
			String subject= "Verify Your passS Email";
			String verificationLink = "http://localhost:8080/auth/verify?token=" + users.getVerificationToken();
			String content=
					"<html>"
					+"<body>"
				    +"<h2>Welcome!</h2>"
				    +"<img src= 'cid:veremail' style='width:200px;'/>"
				    + "<p>Click the link below to verify your account:</p>"
				    +"<a href=\""+verificationLink + "\">Verify Email</a><br><br>"
				    +"</body></html>";
			emailService.sendemail(users.getEmail(),subject,content);
			
		}catch(Exception e){
			throw new RuntimeException(e);
		}
		
	}
	public void verifyEmail(String token) {
	
		//because it's jwt token we should extract using jwtService the email and compare 
		jwtService.validateEmail(token);
		 System.out.println("Verification success !");
	}
}
