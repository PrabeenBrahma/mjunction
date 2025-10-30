package com.example.Mjunction_Test.secuity.config;

import java.io.IOException;

import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Service;
import org.springframework.web.filter.OncePerRequestFilter;

import com.example.Mjunction_Test.entity.UserCredentials;
import com.example.Mjunction_Test.service.UserCredentialService;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.SignatureException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Service
public class JwtAuthenticationFilter extends OncePerRequestFilter {

	public static final org.slf4j.Logger LOGGER = LoggerFactory.getLogger(JwtAuthenticationFilter.class);

	private final UserCredentialService service;

	private final JwtTokenUtil jwtTokenUtil;

	public JwtAuthenticationFilter(JwtTokenUtil jwtTokenUtil, UserCredentialService service) {
		this.jwtTokenUtil = jwtTokenUtil;
		this.service = service;
	}

	public static final String TOKEN_PREFIX = "Bearer";
	public static final String HEADER_STRING = "Authorization";

	@Override
	protected void doFilterInternal(HttpServletRequest req, HttpServletResponse res, FilterChain chain)
			throws IOException, ServletException {
		String header = req.getHeader(HEADER_STRING);

		String usercode = null;
		;
		String jwtToken = null;
		String url = req.getRequestURI();

		if (header != null && header.startsWith(TOKEN_PREFIX)) {
			jwtToken = header.replace(TOKEN_PREFIX, " ");

			try {
				usercode = jwtTokenUtil.getusernameFromToken(jwtToken);
			} catch (IllegalArgumentException e) {
				LOGGER.error("An error occurred while getting username from token", e);
				usercode = "usercode";
			} catch (ExpiredJwtException e) {
				LOGGER.warn("The token is expired and not valid anymore", e);
			} catch (SignatureException e) {
				LOGGER.error("Token is not valid.", e);
			}
		}

		if (usercode != null && SecurityContextHolder.getContext().getAuthentication() == null) {
			UserCredentials userDetails = service.findbyusercode(usercode);

			if (jwtTokenUtil.validateToken(userDetails.getSession_token(), userDetails, url)) {
				UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
						userDetails, null, null);
				authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(req));
				SecurityContextHolder.getContext().setAuthentication(authentication);
				// activityService.saveActivity(req, userDetails, res);
			}
		}

		chain.doFilter(req, res);
	}

}
