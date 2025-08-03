package com.pass.AuthService.config;

import java.net.http.HttpClient;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;


import lombok.RequiredArgsConstructor;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class Securityconfig {
	@Bean  //why bean? -  produces a bean to be managed by the Spring container. //to register an instance of PE implementation (BcryptpasswordEncoder) as spring-managed bean withinthe application context.//- to recognize it as component that can be injected into other part /for example in our case we use in userservice  - to initialized,managed by spring and available in all application referer 
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder() ;
	}

	@Bean
	public SecurityFilterChain securityfilterChain(HttpSecurity http) throws Exception {
		
		http
		.csrf()
		.disable()
		.authorizeHttpRequests()
		.anyRequest()
		.permitAll();
		return http.build();// in this i know it use security filterchain and with http. it get a method to allow or prevent to access the request like any request but which method it use i didn't know.
		//why SecurityFilterChain and HttpSecurity? - 
//Defines a filter chain which is capable of being matched against an HttpServletRequest. in order to decide whether it applies to that request. Used to configure a FilterChainProxy.
//- to define and configure a chain of security filters that process incoming HTTP requests. It serves as the central point for applying security measures to your web application.
//this means the request first pass through this to control the security
		
		//to configure web-based security for specific HTTP requests. 
		
		//because after doing all of this it create 403 forbidden so what is wrong with it 
		//Spring Security enables CSRF protection by default for non-GET requests (like POST, PUT, DELETE). so i have to check first by disabling 
		
	}
}    
