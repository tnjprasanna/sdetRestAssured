package com.api.test;


import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.api.endpoints.Routes;
import com.api.endpoints.UserEndPoints;
import com.api.payload.User;
import com.github.javafaker.Faker;

import io.restassured.response.Response;


public class UserTest {
	
	Faker faker;
	User userPayload;
	 private static Logger logger = null;
	
	
	@BeforeClass
	public void setup() {
		
		faker = new Faker();
		userPayload = new User();
		
		userPayload.setId(faker.idNumber().hashCode());
		System.out.println(faker.idNumber().hashCode());
		userPayload.setUsername(faker.name().username());
		System.out.println(faker.name().username());
		userPayload.setFirstName(faker.name().firstName());
		System.out.println(faker.name().firstName());
		userPayload.setLastName(faker.name().lastName());
		System.out.println(faker.name().lastName());
		userPayload.setEmail(faker.internet().safeEmailAddress());
		System.out.println(faker.internet().safeEmailAddress());
		userPayload.setPassword(faker.internet().password(5,10));
		System.out.println(faker.internet().password(5,10));
		userPayload.setUserStatus(0);
		
		// Create a Logger with class name GFG
		 logger = LogManager.getLogger(this.getClass());
		
		
	}
	
	@Test(priority=1)
	public void testPostUser() {
		logger.info("**************** Creating User **********************");
		Response createUserResponse =	UserEndPoints.CreateUser(userPayload);
		createUserResponse.then().log().all();
		
		Assert.assertEquals(createUserResponse.getStatusCode(), 201);
		
		logger.info("**************** User is Created **********************");
	}
	
	@Test(priority=2)
	public void testGetUsername() {
		
				
		Response response = UserEndPoints.readUser(this.userPayload.getId());
		response.then().log().all();
		Assert.assertEquals(response.statusCode(), 200);	
	}
	
	//@Test(priority=3)
	public void updateUser() {
		
		userPayload.setFirstName(faker.name().firstName());
		userPayload.setLastName(faker.name().lastName());
		userPayload.setEmail(faker.internet().safeEmailAddress());
		
		Response response = UserEndPoints.updateUser(this.userPayload.getUsername(), userPayload);
		response.then().log().body();
		
		Assert.assertEquals(response.getStatusCode(), 200);
		
		//checking after response
		Response responseAfterUpdate = UserEndPoints.readUser(this.userPayload.getId());
		Assert.assertEquals(responseAfterUpdate.getStatusCode(), 200);
	}
	
	public void deleteUserByName() {
		
	 	Response response=UserEndPoints.deleteUser(this.userPayload.getUsername());
	 	Assert.assertEquals(response.getStatusCode(), 200);
	}

}
