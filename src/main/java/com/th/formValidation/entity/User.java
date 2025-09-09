package com.th.formValidation.entity;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class User {
	
	@NotBlank(message = "please enter valid name")
	@Size(min = 3,max = 7,message = "enter between 3 to 7")
private String  Username;
	
	@NotBlank(message = "please enter valid passward")
	@Size(min = 3,max = 7,message = "enter between 3 to 7")
	
private String Password;

public String getUsername() {
	return Username;
}
public void setUsername(String username) {
	Username = username;
}
public String getPassword() {
	return Password;
}
public void setPassword(String password) {
	Password = password;
}

	

}
