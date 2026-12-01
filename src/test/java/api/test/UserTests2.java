package api.test;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import com.github.javafaker.Faker;

import api.endpoints.UserEndPoints2;
import api.payload.User;
import io.restassured.response.Response;

public class UserTests2 {

	Faker faker;
	User userPayload;
	
	public Logger logger;

	@BeforeClass
	public void setupData() {

		faker = new Faker();
		userPayload = new User();

		userPayload.setId(faker.idNumber().hashCode());
		userPayload.setUsername(faker.name().username());
		userPayload.setFirstName(faker.name().firstName());
		userPayload.setLastName(faker.name().lastName());
		userPayload.setEmail(faker.internet().safeEmailAddress());
		userPayload.setPassword(faker.internet().password(5, 10));
		userPayload.setPhone(faker.phoneNumber().cellPhone());
		
		//Logs
		logger = LogManager.getLogger(this.getClass());
	}

	@Test(priority = 1)
	public void testPostUser() {

		logger.info("********** Creating User **********");
		Response response = UserEndPoints2.createUser(userPayload);
		response.then().log().all();

		Assert.assertEquals(response.getStatusCode(), 200);
		logger.info("********** User is created **********");
	}

	@Test(priority = 2)
	public void testGetUserByName() {

		logger.info("********** Reading User Info **********");
		Response response = UserEndPoints2.readUser(this.userPayload.getUsername());
		response.then().log().all();

		Assert.assertEquals(response.getStatusCode(), 200);

		Assert.assertEquals(response.jsonPath().getString("username"), userPayload.getUsername());

		Assert.assertEquals(response.jsonPath().getString("email"), userPayload.getEmail());
		logger.info("********** User Info is displayed **********");
	}

	@Test(priority = 3)
	public void testUpdateUserByName() {

		logger.info("********** Updating User **********");
		// Update data using payload
		userPayload.setFirstName(faker.name().firstName());
		userPayload.setLastName(faker.name().lastName());
		userPayload.setEmail(faker.internet().safeEmailAddress());

		Response response = UserEndPoints2.updateUser(this.userPayload.getUsername(), userPayload);
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(), 200);
		logger.info("********** User is updated **********");

		// Verify updated user data
		Response updatedResponse = UserEndPoints2.readUser(userPayload.getUsername());

		Assert.assertEquals(updatedResponse.getStatusCode(), 200);

		Assert.assertEquals(updatedResponse.jsonPath().getString("firstName"), userPayload.getFirstName());

		Assert.assertEquals(updatedResponse.jsonPath().getString("lastName"), userPayload.getLastName());

		Assert.assertEquals(updatedResponse.jsonPath().getString("email"), userPayload.getEmail());
	}

	@Test(priority = 4)
	public void testDeleteUserByName() {
		logger.info("********** Deleting User **********");
		Response response = UserEndPoints2.deleteUser(this.userPayload.getUsername());
		response.then().log().all();

		Assert.assertEquals(response.getStatusCode(), 200);
		logger.info("********** User is deleted **********");
		
		// Verify that the user no longer exists
		Response deletedResponse = UserEndPoints2.readUser(this.userPayload.getUsername());

		Assert.assertEquals(deletedResponse.getStatusCode(), 404);
		
	}
}
