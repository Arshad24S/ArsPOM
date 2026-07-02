package com.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.orangehrm.actiondriver.ActionDriver;
import com.orangehrm.base.BaseClass;

public class LoginPage {
	
	private ActionDriver actionDriver;
	
	private By userNameFiled = By.name("username");
	private By passwordFiled = By.cssSelector("input[type='password']");
	private By loginButton= By.xpath("//button[normalize-space()='Login']");
	private By errorMessage = By.xpath("//p[@class='oxd-text oxd-text--p oxd-alert-content-text']");

//	public LoginPage(WebDriver driver) {
//		this.actionDriver= new ActionDriver(driver);
//	}
	
	
	public LoginPage(WebDriver driver) {
		this.actionDriver=BaseClass.getActionDriver();
	}
	//Method to perform login
	public void login(String username, String password) {
		actionDriver.enterText(userNameFiled, username);
		actionDriver.enterText(passwordFiled, password);
		actionDriver.click(loginButton);
	}
	
	//mehod to check if error message is displayed
	public boolean isErrorMessageDisplayed() {
		return actionDriver.isDisplayed(errorMessage);
	}
	
	//method to get the text from error message
	public String getErrorMessageText() {
		return actionDriver.getText(errorMessage);
	}
	
	//verify if error is correct or not
	public boolean verfiyErrorMessage(String expectedError ) {
		return actionDriver.compareText(errorMessage, expectedError);
	}
}
