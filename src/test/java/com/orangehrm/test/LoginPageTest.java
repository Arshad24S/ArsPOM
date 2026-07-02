package com.orangehrm.test;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.orangehrm.base.BaseClass;
import com.orangehrm.pages.HomePage;
import com.orangehrm.pages.LoginPage;

public class LoginPageTest extends BaseClass{

	private LoginPage loginpage;
	private HomePage homepage;
	
	@BeforeMethod
	public void setupPages() {
	 loginpage =	new LoginPage(getDriver());
	 homepage= new HomePage(getDriver());
		
	}
	@Test
	public void verfiyValidLoginTest() {
		loginpage.login("Admin", "admin123");
		Assert.assertTrue(homepage.isAdminTabVisible(), "Admin tab should be visible after successfull login ");
		homepage.logout();
		staticWait(2);
	}
	
	@Test
	public void inValidLoginTest() {
		
		loginpage.login("admin", "admin");
		String expectedErrorMessage ="Invalid credentials1";
		Assert.assertTrue(loginpage.verfiyErrorMessage(expectedErrorMessage),"Test Faied: Invalid error message");
		
	}
}
