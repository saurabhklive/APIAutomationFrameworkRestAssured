package com.api.base;

import io.restassured.specification.RequestSpecification;
import static io.restassured.RestAssured.*;

import com.api.models.request.LoginRequest;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class BaseService {
	
	//This class is responsible for handling
	//Base URI
	//CREATING THE REQUEST
	//HANDLING THE RESPONSE
	
	
	private static final String BASE_URL = "http://64.227.160.186:8080";           // (Constant-always in uppercase and final,if final variable make it static)
	
	//private static final String BASE_URL = "https://reqres.in";  // ✅ updated
	//static variable is - class variable
	private RequestSpecification requestspecification;
	//instance variable
	//constructor-used to initialise instance variable not staic or class variable
	public BaseService() {
		requestspecification=given().baseUri(BASE_URL);
		//given()-will return requestspecification
	}
	
	//we need 3 thing to make a post request
	
//	protected Response postRequest(String payload,String endpoint) {
//		return requestspecification.contentType(ContentType.JSON).body(payload).post(endpoint);
//	}
	
	protected Response postRequest(Object payload,String endpoint) {
		return requestspecification.contentType(ContentType.JSON).body(payload).post(endpoint);
	}
	
	public void setAuthToken(String token) {
		requestspecification.header("Authorization", "Bearer " + token);
	}
	
	public Response getRequest(String endpoint) {
		return requestspecification.get(endpoint);
	}
	
	

}
