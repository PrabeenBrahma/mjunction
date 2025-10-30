package com.example.Mjunction_Test.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.Mjunction_Test.entity.Menu;
import com.example.Mjunction_Test.entity.UserCredentials;
import com.example.Mjunction_Test.entity.Userlog;
import com.example.Mjunction_Test.secuity.config.JwtTokenUtil;
import com.example.Mjunction_Test.service.GenerateUUIDService;
import com.example.Mjunction_Test.service.UserCredentialService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@CrossOrigin
@RequestMapping("/mjunction")
public class LoginController {

	@Autowired
	HttpServletRequest request;

	@Autowired
	GenerateUUIDService serviceuuid;

	@Autowired
	JwtTokenUtil util;

	@Autowired(required = true)
	private UserCredentialService service;

	@GetMapping("/Demo")
	public String demo() {
		return "demo";
	}

	@PostMapping("/loggedin")
	public Userlog login(@RequestBody UserCredentials us) {
		Userlog log = new Userlog();
		JwtTokenUtil jwtObj = new JwtTokenUtil();
		UserCredentials u = service.findbyusercodepassword(us.getUsercode(), us.getUserpassword()); 
		List<Menu> menu=service.findAllMenu();
		System.out.println(menu.toString());
		if (u != null) {
			String token = jwtObj.generateToken(us);
			service.updatetoken(token, us.getUsercode());
			System.out.println(token);
			String loginmessage = "login Successfull";
			log.setMsgResponse(loginmessage);
			log.setToken(token);
			log.setMenus(menu);
			return log;
		} else {
			String loginmessage = "login Failed";
			log.setMsgResponse(loginmessage);
			log.setToken("null");
			return log;

		}

	}

	@GetMapping(value = "/findAll")
	public List<UserCredentials> getAllDetails() {
		List<UserCredentials> user = service.findAll();

		return user;
	}

	
	@PostMapping("/signup")
	public Userlog signup(@RequestBody UserCredentials us) {
		JwtTokenUtil jwtObj = new JwtTokenUtil();
		String token = jwtObj.generateToken(us);
		Userlog log = new Userlog();
		if(us.getUserpassword().equalsIgnoreCase(us.getConfirmPassword())) {
			UserCredentials user=new UserCredentials();
			user.setUsercode(us.getUsercode());
			user.setUserpassword(us.getUserpassword());
			user.setConfirmPassword(us.getConfirmPassword());
			user.setSession_token(token);
			service.createusercodepassword(user);
			log.setMsgResponse("Profile Created Successfully");
			log.setToken(token);
			return log;
		}
		
		log.setMsgResponse("Profile Not Created");
	return log;
	}
}
