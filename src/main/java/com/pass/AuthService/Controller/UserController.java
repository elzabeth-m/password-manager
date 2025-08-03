package com.pass.AuthService.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.pass.AuthService.Entity.User;
import com.pass.AuthService.Service.UserService;

@RestController
@RequestMapping("/auth")
public class UserController {
    @Autowired
	private UserService userService;
	@PostMapping("/register")
	//we need a method which accept user information and allow to save 
	public void  RegisterUser(@RequestBody User user ) {//how to accept from user 
		userService.saveUser(user);
	}
	//so inorder to verify i should extract the token from the url - so to do so in spring - we use RequestParam annotation
	//RequestParam annotation enable the extraction from the url or form data submited by user
	//Extracting Query Parameters---It allows you to easily retrieve values from the query string of a URL, which are typically appended after a **question mark**
	//parameter we pass because the url have after questionmark name and value pair in our case name/value token and 
	@GetMapping("/verify")
	public void VerifyUser(@RequestParam("token")String token) {
		//in this case we pass this token to verify email
		userService.verifyemail(token);
	}
}
//what ca