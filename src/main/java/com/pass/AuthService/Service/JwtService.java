package com.pass.AuthService.Service;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.pass.AuthService.Entity.User;
import com.pass.AuthService.Repository.UserRepo;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtService {

	@Autowired
	private UserRepo userRepo;
	private String SECRET = "ZjhkZjUxN2Q2MDE2N2NhODRlNDQ0Nzg0MzliZDcxY2Q4N2FmM2E5ZGE5MGUxNjA1";

	public String generatetoken(String useremail) {
		Map<String,Object> claims = new HashMap<>();
		return createToken(claims,useremail);
		
	}

	private String createToken(Map<String, Object> claims, String useremail) {
		
		return Jwts.builder()
				.setClaims(claims)
				.setSubject(useremail)
				.setIssuedAt(new Date())
				.setExpiration(new Date(System.currentTimeMillis() + (3600 * 1000)))
				.signWith(getSignKey(), SignatureAlgorithm.HS256)
				.compact();
	}

	private Key getSignKey() {
		byte[] keyBytes = io.jsonwebtoken.io.Decoders.BASE64.decode(SECRET);
		return Keys.hmacShaKeyFor(keyBytes);
	}

	public void validateEmail(String token) {
		final String userEmail = extractEmail(token);
		final boolean expired= tokenExpiration(token);
		
		Optional<User> userOptional = userRepo.findByEmail(userEmail);
        User user = userOptional.get();
        //it didn't enter here
        if(userOptional.isPresent() && expired == false) {
        	System.out.println("hey to change to true");
        	
        	user.setEmailverification(true);
        	userRepo.save(user);
        	
        }
        
	}

	private String extractEmail(String token) {
		return extractClaim(token,Claims::getSubject);
		
	}

	private <T> T extractClaim(String token, Function<Claims,T>claimsResolver) {
		
		final Claims claims=etractAllClaims(token);
		
		return claimsResolver.apply(claims);
	}

	private Claims etractAllClaims(String token) {
		return Jwts.parser()   
				.setSigningKey(getSignKey())
				.build()
				.parseClaimsJws(token)
				.getBody();
	}

	public Boolean tokenExpiration(String token) {
		System.out.println("hey token expiration");
		return extractExpiration(token).before(new Date());//if expiration is not before this date it return false so if it return false verification not succed
	// there is a meaning problem in this - when token send 
		//it start to count expiration time from time it registred 
		//so let say user registered 10:10 - expiration time is 15 minuite so user sent verification token - so let say user click verification token 
		//after 5 minuite it registred - 10:15 - so if the expiration time is 10:25 so the the epiration time is after current time not before 
		// mean 10:25 is after 10:15 so the return statement become false 
		//then if it is false - mean it didn't expired if it is true it expired 
	}

	private Date extractExpiration(String token) {
		System.out.println("hey extract expiration");
		return extractClaim(token,Claims::getExpiration);
	}
	
	

}
