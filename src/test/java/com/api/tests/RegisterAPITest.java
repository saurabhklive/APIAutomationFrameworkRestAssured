package com.api.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.api.base.AuthService;
import com.api.models.request.SignUpRequest;

import io.restassured.response.Response;

public class RegisterAPITest {
	@Test(description = "Verfiy SignUp Test")
	public void createAccountTest() {
		SignUpRequest signUpRequest = new SignUpRequest.Builder()
			    .username("sklive1235")
			    .email("sgprodlive@yopmail.com")
			    .firstName("Disha")
			    .password("disha123")
			    .lastName("Bhatt")
			    .mobileNumber("7777777776")
			    .build();

				
				
				AuthService authService = new AuthService();
				Response response = authService.signUp(signUpRequest);
				System.out.println(response.asPrettyString());
				Assert.assertEquals(response.asPrettyString(), "User registered successfully!", "SignUp Fail");
		
				
		
	}

}
