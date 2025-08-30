package com.api.endpoints;

import static io.restassured.RestAssured.*;

import com.api.payload.User;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class UserEndPoints {
	
	public static Response CreateUser(User payload) {
		
		
		Response response = given()
			.contentType(ContentType.JSON)
			.accept(ContentType.JSON)
			.body(payload)
		.when()
			.post(Routes.post_url);
		
		return response;
	}
	
	public static Response readUser(int id) {
		
		System.out.println("read ID "+id);
		Response response = given()
			.pathParam("id", id)
			.when()
			.get(Routes.get_url);
			System.out.println("readUser: "+ Routes.get_url);
		return response;
	}
	
	public static Response updateUser(String userName, User payload) {
		
		
		Response response = given()
			.contentType(ContentType.JSON)
			.accept(ContentType.JSON)
			.pathParam("userName", userName)
			.body(payload)
		.when()
			.put(Routes.update_url);
		
		return response;
	}
	
	public static Response deleteUser(String username) {
		
		
		Response response = given()
				.pathParam("username", username)
			.when()
				.delete(Routes.delete_url);
			
			return response;
		
	
	}

}
