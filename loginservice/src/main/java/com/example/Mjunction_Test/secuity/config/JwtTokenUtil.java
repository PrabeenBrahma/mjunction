package com.example.Mjunction_Test.secuity.config;


import java.util.Date;
import java.util.function.Function;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.example.Mjunction_Test.entity.UserCredentials;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

@Service
public class JwtTokenUtil {

	public static final Logger LOGGER = LoggerFactory.getLogger(JwtTokenUtil.class);

	public static final long ACCESS_TOKEN_VALIDITY_SECONDS = 5 * 60 * 60; // 5 hours
	public static final String SIGNING_KEY = "mjunction";
	
	public String getusernameFromToken(String jwtToken) {
		return getClaimFromToken(jwtToken,Claims::getSubject);
	}

	// Get expiration date from token
	public Date getExpirationDateFromToken(String token) {
		return getClaimFromToken(token, Claims::getExpiration);
	}

	public <T> T getClaimFromToken(String token, Function<Claims, T> claimsResolver) {
		final Claims claims = getAllClaimsFromToken(token);
		return claimsResolver.apply(claims);
	}

	private Claims getAllClaimsFromToken(String token) {
		return Jwts.parser().setSigningKey(SIGNING_KEY).parseClaimsJws(token).getBody();
	}

	// Token has expired Check
	private Boolean isTokenExpired(String token) {
		final Date expiration = getExpirationDateFromToken(token);
		return expiration.before(new Date());
	}

	public String generateToken(UserCredentials cred) {
		Claims claims = Jwts.claims().setSubject(cred.getUsercode());
		return Jwts.builder().setClaims(claims).setIssuer("mjunction").setIssuedAt(new Date())
				.setExpiration(new Date(System.currentTimeMillis() + ACCESS_TOKEN_VALIDITY_SECONDS * 1000))
				.signWith(SignatureAlgorithm.HS512, SIGNING_KEY).compact();
	}

	public Boolean validateToken(String token, UserCredentials userDetails, String url) {
	    if (url.contains("loggedin")) {
	        return true;
	    }

	    try {
	        String username = getusernameFromToken(token);
	        return username.equals(userDetails.getUsercode()) && !isTokenExpired(token);
	    } catch (ExpiredJwtException e) {
	        LOGGER.warn("Token expired for usercode: {}", userDetails.getUsercode());
	        return false;
	    } catch (JwtException e) {
	        LOGGER.error("Error validating token for usercode: {}", userDetails.getUsercode(), e);
	        return false;
	    }
	}
}
