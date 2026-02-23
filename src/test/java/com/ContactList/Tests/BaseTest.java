package com.ContactList.Tests;

import java.lang.reflect.Method;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import com.ContactList.Utils.ExtentManager;

import io.restassured.RestAssured;

public class BaseTest {
	


	@BeforeClass
	public void setup() {
		RestAssured.baseURI = "https://thinking-tester-contact-list.herokuapp.com";
	}

	@BeforeMethod
	public void setupTest(Method method) {
	    ExtentManager.createTest(method.getName());
	}

	@AfterMethod
	public void tearDownTest(ITestResult result) {

	    if (result.getStatus() == ITestResult.SUCCESS) {
	        ExtentManager.getTest().pass("Test Passed");
	    } else if (result.getStatus() == ITestResult.FAILURE) {
	        ExtentManager.getTest().fail(result.getThrowable());
	    }

	    ExtentManager.flush();
	
	}
}
