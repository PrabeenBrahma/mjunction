package com.example.Mjunction_Test.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Mjunction_Test.entity.Menu;
import com.example.Mjunction_Test.entity.UserCredentials;
import com.example.Mjunction_Test.repository.MenuRepository;
import com.example.Mjunction_Test.repository.UserCredentialsRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class UserCredentialService {

	@Autowired
    UserCredentialsRepository credRepo;
	
	@Autowired
	MenuRepository menuRepo;
	
	
	public UserCredentials findbyusercodepassword(String usercode,String userpasssword) {
		
		UserCredentials user=credRepo.findbyusercodeandpassword(usercode, userpasssword);
		
		return user;
		
	}
	
	public List<UserCredentials> findAll(){
		return credRepo.findAll();
	}
	public UserCredentials findbyusercode(String usercode) {
		return credRepo.findbyusercode(usercode);
	}

	public void updatetoken(String token,String usercode) {
		
		credRepo.updateSessionToken(token,usercode);
	}

	

	public UserCredentials createusercodepassword(UserCredentials user) {
		UserCredentials users= credRepo.save(user);
		return users;
	}

	public List<Menu> findAllMenu() {
		List<Menu> menu=menuRepo.findAll();
		return menu;
	}

	

	
}
