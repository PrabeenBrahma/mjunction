package com.example.Mjunction_Test.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="button_seq")
public class Menu {
	@Id
	private int buttonid;
	private String description;
	private boolean status;
	private String url;
	
	public int getButtonid() {
		return buttonid;
	}
	public void setButtonid(int buttonid) {
		this.buttonid = buttonid;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public boolean isStatus() {
		return status;
	}
	public void setStatus(boolean status) {
		this.status = status;
	}
	public String getUrl() {
		return url;
	}
	public void setUrl(String url) {
		this.url = url;
	}
	
	
	

}
