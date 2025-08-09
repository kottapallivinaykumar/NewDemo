package com.user.dto;

public class User {
	
	private String name;
	private String courses;
	private String email;
	private String password;
	
	
	
	public User(String name, String courses, String email, String password) {
		
		this.name = name;
		this.courses = courses;
		this.email = email;
		this.password = password;
	}
	
	public User() {}
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getCourses() {
		return courses;
	}
	public void setCourses(String courses) {
		this.courses = courses;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	
	
	

}
