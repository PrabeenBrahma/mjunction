package com.example.Mjunction_Test.entity;

import jakarta.persistence.Id;

@jakarta.persistence.Entity
@jakarta.persistence.Table(name = "user_credentials")
public class UserCredentials {
	@Id
	private int idUser_Credentials;
	private String usercode;
	
	private String userpassword;
	private String session_token;
	private String confirmPassword;

	public String getConfirmPassword() {
		return confirmPassword;
	}

	public void setConfirmPassword(String confirmPassword) {
		this.confirmPassword = confirmPassword;
	}

	public String getSession_token() {
		return session_token;
	}

	public void setSession_token(String session_token) {
		this.session_token = session_token;
	}

	public int getIdUser_Credentials() {
		return idUser_Credentials;
	}

	public void setIdUser_Credentials(int idUser_Credentials) {
		this.idUser_Credentials = idUser_Credentials;
	}

	public String getUsercode() {
		return usercode;
	}

	public void setUsercode(String usercode) {
		this.usercode = usercode;
	}

	public String getUserpassword() {
		return userpassword;
	}

	public void setUserpassword(String userpassword) {
		this.userpassword = userpassword;
	}

}
