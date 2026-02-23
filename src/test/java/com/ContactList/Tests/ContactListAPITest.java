package com.ContactList.Tests;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.ContactList.Pojos.*;
import com.ContactList.Utils.ExtentManager;

import static io.restassured.RestAssured.*;

public class ContactListAPITest extends BaseTest {

	public String contactId;
	public static String token;
	String dynamicEmail = "johnd" + System.currentTimeMillis() + "@mail.com";

	@Test(priority = 1)
	public void TC01_addUser() {
		ExtentManager.getTest().info("Creating user");

	    // API Call
		UserRequest request = new UserRequest();
		request.setFirstName("John");
		request.setLastName("Doe");
		request.setEmail(dynamicEmail);
		request.setPassword("Password123");

		// ✅ Send Request and Store Response
		Response response = given().contentType(ContentType.JSON).body(request).when().post("/users");

		// ✅ Validate Status Code
		response.then().statusCode(201);

		// ✅ Deserialize Response
		UserResponse userResponse = response.as(UserResponse.class);

		token = response.jsonPath().getString("token");

		Assert.assertNotNull(token);
		Assert.assertEquals(userResponse.getUser().getFirstName(), "John");

		// ✅ Validate Status Code using Response
		Assert.assertEquals(response.getStatusCode(), 201);
		// ✅ Validate Status Message using Response
		String message = response.getStatusLine();

		Assert.assertTrue(message.contains("Created"));
		System.out.println("TC01_Status Massage is validated!" + message);

		// ✅ Log response body
		response.then().log().body();
		
		 ExtentManager.getTest().pass("User created successfully");
	}

	@Test(priority = 2)
	public void TC02_getUserProfile() {
		ExtentManager.getTest().info("Started Get request for created user");
		Response response = given().header("Authorization", "Bearer " + token).when().get("/users/me");

		response.then().statusCode(200);

		User user = response.as(User.class);

		Assert.assertEquals(user.getFirstName(), "John");
		Assert.assertEquals(user.getEmail(), dynamicEmail);

		// ✅ Validate Status Code using Response
		Assert.assertEquals(response.getStatusCode(), 200);
		// ✅ Validate Status Message using Response
		String message = response.getStatusLine();

		Assert.assertTrue(message.contains("OK"));
		System.out.println("TC02_Status Massage is validated!" + message);
		ExtentManager.getTest().pass(" Get user request completed successfully");
	}

	@Test(priority = 3, dependsOnMethods = "TC01_addUser")
	public void TC03_UpdateUser() {
		ExtentManager.getTest().info("Updating user");

		UserRequest request = new UserRequest();
		request.setFirstName("Jaenna");
		request.setLastName("Waalsh");
		request.setEmail(dynamicEmail);
		request.setPassword("NewPassword123");

		Response response = given().header("Authorization", "Bearer " + token).contentType(ContentType.JSON)
				.body(request).when().patch("/users/me");

		response.then().statusCode(200);

		// ✅ Validate Status Code using Response
		Assert.assertEquals(response.getStatusCode(), 200);
		// ✅ Validate Status Message using Response
		String message = response.getStatusLine();

		Assert.assertTrue(message.contains("OK"));
		System.out.println("TC03_Status Massage is validated!" + message);
		ExtentManager.getTest().pass("User updated successfully");
	}

	@Test(priority = 4)
	public void TC04_loginUser() {
		ExtentManager.getTest().info("User logging into contact application");
		LoginRequest request = new LoginRequest();
		request.setEmail(dynamicEmail);
		request.setPassword("NewPassword123");

		Response response = given().contentType(ContentType.JSON).body(request).when().post("/users/login");

		response.then().statusCode(200);

		UserResponse userResponse = response.as(UserResponse.class);

		Assert.assertNotNull(userResponse.getToken());

		// ✅ Validate Status Code using Response
		Assert.assertEquals(response.getStatusCode(), 200);
		// ✅ Validate Status Message using Response
		String message = response.getStatusLine();

		Assert.assertTrue(message.contains("OK"));
		System.out.println("TC04_Status Massage is validated!" + message);
		ExtentManager.getTest().pass("User logged into application successfully");
	}

	@Test(priority = 5)
	public void TC05_addContact() {
		ExtentManager.getTest().info("Started adding Contact ");
		ContactRequest request = new ContactRequest();
		request.setFirstName("Alice");
		request.setLastName("Smith");
		request.setBirthdate("1990-01-01");
		request.setEmail("alice@mail.com");
		request.setPhone("1234567890");
		request.setStreet1("Street 1");
		request.setCity("City");
		request.setStateProvince("State");
		request.setPostalCode("12345");
		request.setCountry("USA");

		Response response = given().header("Authorization", "Bearer " + token).contentType(ContentType.JSON)
				.body(request).when().post("/contacts");

		response.then().statusCode(201);

		contactId = response.jsonPath().getString("_id");
		System.out.println("TC05_Contact Added:  " + contactId);

		Assert.assertNotNull(contactId);

		// ✅ Validate Status Code using Response
		Assert.assertEquals(response.getStatusCode(), 201);
		// ✅ Validate Status Message using Response
		String message = response.getStatusLine();

		Assert.assertTrue(message.contains("Created"));
		System.out.println("TC05_Status Massage is validated!" + message);
		ExtentManager.getTest().pass("Contact is added successfully");
	}

	@Test(priority = 6)
	public void TC06_getContactlist() {
		ExtentManager.getTest().info("Started request to get ContactList ");
		Response response = given().header("Authorization", "Bearer " + token).when().get("/contacts/");

		response.then().statusCode(200);

		// ✅ Validate Status Code using Response
		Assert.assertEquals(response.getStatusCode(), 200);
		// ✅ Validate Status Message using Response
		String message = response.getStatusLine();

		Assert.assertTrue(message.contains("OK"));
		System.out.println("TC06_Status Massage is validated!" + message);
		// System.out.println("Contact Id :" + contactId);
		ExtentManager.getTest().pass("Get Contactlist request completed successfully");
	}

	@Test(priority = 7)
	public void TC07_getContact() {
		ExtentManager.getTest().info("Started get single contact request");
		Response response = given().header("Authorization", "Bearer " + token).when().get("/contacts/" + contactId);

		response.then().statusCode(200);

		// ✅ Validate Status Code using Response
		Assert.assertEquals(response.getStatusCode(), 200);
		// ✅ Validate Status Message using Response
		String message = response.getStatusLine();

		Assert.assertTrue(message.contains("OK"));
		System.out.println("TC07_Status Massage is validated!" + message);
		System.out.println("Contact Id :" + contactId);
		ExtentManager.getTest().pass("Get single Contact request completed successfully");
	}
	
	@Test(priority = 8)
	public void TC08_updateCompleteContact() {
		ExtentManager.getTest().info("Started updating contact request");
		System.out.println("Contact Id :" + contactId);
		ContactRequest request = new ContactRequest();
		request.setFirstName("Mlice");
		request.setLastName("Yash");
		request.setBirthdate("1990-01-01");
		request.setEmail("Test@mail.com");
		request.setPhone("1234567810");
		request.setStreet1("Street 10");
		request.setCity("London");
		request.setStateProvince("State");
		request.setPostalCode("12545");
		request.setCountry("UK");

		Response response = given().header("Authorization", "Bearer " + token).contentType(ContentType.JSON)
				.body(request).when().patch("/contacts/" + contactId);

		response.then().statusCode(200);

		ContactResponse contactResponse = response.as(ContactResponse.class);

		Assert.assertEquals(contactResponse.getEmail(), "test@mail.com");
		response.then().statusCode(200);
		// ✅ Validate Status Code using Response
		Assert.assertEquals(response.getStatusCode(), 200);
		// ✅ Validate Status Message using Response
		String message = response.getStatusLine();
		Assert.assertTrue(message.contains("OK"));
		System.out.println("TC08_Status Massage is validated!" + message);
		ExtentManager.getTest().pass("Update Contact request completed successfully");
	}

	@Test(priority = 9)
	public void TC09_updatePartialContact() {
		ExtentManager.getTest().info("Started Partial Update contact request");
	    // Debug: check contactId
	    Assert.assertNotNull(contactId, "Contact ID is null! Add contact first.");
	    System.out.println("Contact Id: " + contactId);

	    ContactRequest request = new ContactRequest();
		request.setFirstName("Ansaa");
		request.setLastName("Yash");
		request.setBirthdate("1990-01-01");
		request.setEmail("Test@mail.com");
		request.setPhone("1234567810");
		request.setStreet1("Street 10");
		request.setCity("London");
		request.setStateProvince("State");
		request.setPostalCode("12545");
		request.setCountry("UK");

	  /*  ContactRequest request = new ContactRequest();
	    request.setFirstName("Ansaa");
	    request.setLastName("Wlsaah");
	    request.setEmail("alicesaaaa3QA@mail.com");  // ✅ Include mandatory field*/

	    Response response = given()
	            .header("Authorization", "Bearer " + token)
	            .contentType(ContentType.JSON)
	            .body(request)
	    .when()
	            .patch("/contacts/" + contactId);

	    // Log full response to see API message
	    response.then().log().all();

	    // Validate response
	    response.then().statusCode(200);

	    ContactResponse contactResponse = response.as(ContactResponse.class);

	    Assert.assertEquals(contactResponse.getFirstName(), "Ansaa");
	   

	    // Optional: validate status line
	    String message = response.getStatusLine();
	    Assert.assertTrue(message.contains("OK"));
	    System.out.println("TC09_Status Message validated: " + message);
	    ExtentManager.getTest().pass("Partial Update Contact request completed successfully");
	}

	@Test(priority = 10)
	public void TC10_logoutUser() {
		ExtentManager.getTest().info("Started user logging out request");
		Response response = given().header("Authorization", "Bearer " + token).when().post("/users/logout");

		response.then().statusCode(200);
		// ✅ Validate Status Code using Response
		Assert.assertEquals(response.getStatusCode(), 200);
		// ✅ Validate Status Message using Response
		String message = response.getStatusLine();

		Assert.assertTrue(message.contains("OK"));
		System.out.println("TC10_Status Massage is validated!" + message);
		ExtentManager.getTest().pass("User is logged out successfully");
	}
}