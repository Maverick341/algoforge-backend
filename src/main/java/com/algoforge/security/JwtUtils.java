package com.algoforge.security;

import java.util.Date;
import java.util.Map;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.algoforge.entities.User;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;

@Component
public class JwtUtils {
	@Value("${jwt.secret}")
	private String jwtSecret;
	
	@Value("${jwt.expiration}")
	private long jwtExpirationTime;
	private SecretKey secretKey;
	
	@PostConstruct
	public void myInit() {
		secretKey=Keys.hmacShaKeyFor(jwtSecret.getBytes(java.nio.charset.StandardCharsets.UTF_8));
	}
	
	public String generateJwt(User details) {
		Date now = new Date();
		
		return Jwts
				.builder()
				.subject(details.getEmail())
				.issuedAt(now)
				.expiration(new Date(now.getTime()+jwtExpirationTime))
				.claims(Map.of("user_id", details.getId(), "user_role", details.getRole().name()))
				.signWith(secretKey)
				.compact();
	}
	
	public Claims verifyJwt(String jwt) {
		return Jwts.parser()
				.verifyWith(secretKey)
				.build()
				.parseSignedClaims(jwt)
				.getPayload();
	}
}
