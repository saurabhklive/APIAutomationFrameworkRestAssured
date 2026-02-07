package com.api.tests;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertNotNull;
import static org.testng.Assert.assertTrue;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.api.base.AuthService;
import com.api.models.request.LoginRequest;
import com.api.models.response.LoginResponse;

import io.restassured.response.Response;

public class LoginAPITest3 {
	
	//Login end point belongs to AuthService so create object of AuthService
	
	@Test(description = "Verfiy Login Test")
	public void loginTest() {
		
		LoginRequest loginRequest = new LoginRequest("test1234", "test1234");
		
		AuthService authService = new AuthService();
		//Response response = authService.login("{\"email\": \"test1234\", \"password\": \"test1234\"}");
		
		//Response response = authService.login("{\"username\": \"test1234\", \"password\": \"test1234\"}");
		Response response = authService.login(loginRequest);

//		System.out.println(response.asPrettyString());
//		System.out.println(response.getStatusCode());
//		// Assert status code is 200 OK
//		assertEquals(response.getStatusCode(), 200, "Expected status code 200");
		
		LoginResponse loginResponse = response.as(LoginResponse.class);
		
		System.out.println(response.asPrettyString());
		System.out.println(response.getStatusCode());
		System.out.println(loginResponse.getToken());
		System.out.println(loginResponse.getEmail());
		System.out.println(loginResponse.getId());
		Assert.assertTrue(loginResponse.getToken()!=null);
		Assert.assertEquals(loginResponse.getEmail(), "srking7783@gmail.com", "Wrong email");
		Assert.assertEquals(loginResponse.getId(), 100, "Wrong ID");
		
		// Assert status code is 200 OK
		assertEquals(response.getStatusCode(), 200, "Expected status code 200");

	}

}
