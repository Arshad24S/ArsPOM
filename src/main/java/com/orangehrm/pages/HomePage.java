package com.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.orangehrm.actiondriver.ActionDriver;
import com.orangehrm.base.BaseClass;

public class HomePage {
	private ActionDriver actionDriver;
	
	// define locators using By class
	private By adminTab = By.xpath("//span[normalize-space()='Admin']");
	private By userIDButton = By.xpath("//p[@class='oxd-userdropdown-name']");
	private By logoutButton=By.xpath("//a[normalize-space()='Logout']");
	private By oranageHRMlogo = By.xpath("//img[@alt='client brand banner']");
	

//	public HomePage(WebDriver driver) {
//		this.actionDriver= new ActionDriver(driver);
//	}
	
	
	// intilize the ActionDriver object by passing webdriver instance
	public HomePage(WebDriver driver) {
		this.actionDriver=BaseClass.getActionDriver();
	}
	
	//method to verify if admin tab is visible
	public boolean isAdminTabVisible() {
		return actionDriver.isDisplayed(adminTab);
	}
	//method to verify if logo is visible
	public boolean verifyOrangeHRMlogo() {
		return actionDriver.isDisplayed(oranageHRMlogo);
	}
	
	//Method to perform logout
	public void logout() {
		actionDriver.click(userIDButton);
		actionDriver.click(logoutButton);
	}
	
}
