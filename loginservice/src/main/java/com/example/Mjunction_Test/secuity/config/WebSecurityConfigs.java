package com.example.Mjunction_Test.secuity.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

import com.example.Mjunction_Test.service.UserCredentialService;

@Configuration
@EnableWebSecurity
@EnableWebMvc
public class WebSecurityConfigs {
	private final JwtTokenUtil jwtTokenUtil;
	private final UserCredentialService service;

	public WebSecurityConfigs(JwtTokenUtil jwtTokenUtil, UserCredentialService service) {
		this.jwtTokenUtil = jwtTokenUtil;
		this.service = service;
	}

	@Bean
	PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

	JwtAuthenticationFilter jwtAuthenticationFilter() {
		return new JwtAuthenticationFilter(jwtTokenUtil, service);
	}

	JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint() {
		return new JwtAuthenticationEntryPoint();
	}

	@Bean

	AccessDeniedHandler accessDeniedHandler() {
		return new JwtAuthenticationEntryPoint(); // Replace with your actual implementation
	}

	@Bean
	SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http.csrf().disable().authorizeHttpRequests().requestMatchers(new String[]{"/mjunction/loggedin","/mjunction/signup"}).permitAll().anyRequest()
				.authenticated().and().exceptionHandling().accessDeniedHandler(accessDeniedHandler())
				.authenticationEntryPoint(jwtAuthenticationEntryPoint()).and()
				.addFilterAfter(jwtAuthenticationFilter(), UsernamePasswordAuthenticationFilter.class);

		// Disable frame options to enable H2 console
		http.headers().frameOptions().disable();

		return http.build();
	}
}
