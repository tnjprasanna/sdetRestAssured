package com.api.test;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.api.endpoints.UserEndPoints;
import com.api.payload.User;
import com.api.utilities.DataProviders;

import io.restassured.response.Response;

public class DDTest {
	
		//public static Logger logger;
	 
	 
	@Test(priority=1,dataProvider="Data",dataProviderClass=DataProviders.class)
	public void testPostUser(String id, String UserName, String FirstName, String LastName, String	Email, String Password) {
		//logger.info("**************** Creating User **********************");
		User userPayload = new User();
		userPayload.setId(Integer.parseInt(id));
		userPayload.setUsername(UserName);
		userPayload.setFirstName(FirstName);
		userPayload.setLastName(LastName);
		userPayload.setEmail(Email);
		userPayload.setPassword(Password);
		
		Response response = UserEndPoints.CreateUser(userPayload);
		response.then().log().all();
		//logger = LogManager.getLogger(this.getClass());
		Assert.assertEquals(response.getStatusCode(), 201);
		//logger.info("**************** User is Created **********************");
	}
	
	//@Test(priority=2,dataProvider="UserNames",dataProviderClass=DataProviders.class)
	public void testDeleteUserByName(String UserName) {
		
		Response response = UserEndPoints.deleteUser(UserName);
		Assert.assertEquals(response.getStatusCode(), 200);
	}

}
