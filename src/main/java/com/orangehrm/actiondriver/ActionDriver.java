package com.orangehrm.actiondriver;

import java.time.Duration;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.orangehrm.base.BaseClass;

public class ActionDriver {

	private WebDriver driver;
	private WebDriverWait wait;
	public static final Logger logger = BaseClass.logger;

	public ActionDriver(WebDriver driver) {
		this.driver = driver;
		int explicitWait = Integer.parseInt(BaseClass.getProp().getProperty("explicitWait"));
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(explicitWait));
		logger.info("Webdriver instance is created.");
	}

	// Method to click an element
	public void click(By by) {
		try {
			waitForElementToBeClickable(by);
			driver.findElement(by).click();
			logger.info("click an element");
		} catch (Exception e) {
			System.out.println("unable to click element: " + e.getMessage());
			logger.error("unable to click element");
		}
	}

	// Method to enter text into an input field
	public void enterText(By by, String value) {
		try {
			waitForElementToBeVisible(by);
//			driver.findElement(by).clear();
//			driver.findElement(by).sendKeys(value);
			WebElement element= driver.findElement(by);
			element.clear();
			element.sendKeys(value);
			logger.info("value entered: "+ value);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			logger.error("unable to enter the valid in inputbox: " + e.getMessage());
		}
	}

	// wait for element to be clickable
	private void waitForElementToBeClickable(By by) {
		try {
			wait.until(ExpectedConditions.elementToBeClickable(by));
		} catch (Exception e) {
			logger.error("element is not clickable: " + e.getMessage());
		}
	}

	// method to get text from an input field
	public String getText(By by) {
		try {
			waitForElementToBeVisible(by);
			return driver.findElement(by).getText();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			logger.error("unable to get the text: " + e.getMessage());
			return "";
		}
	}
	
	// method to compare two text -- changed the return type
	public boolean compareText(By by, String expectedText) {
		try {
			waitForElementToBeVisible(by);
			String actualText = driver.findElement(by).getText();
			if (expectedText.equals(actualText)) {
				logger.info("Texts are Matching:" +actualText+ " equals "+expectedText);
			return true;
			}
			else {
				
				logger.info("Texts are not Matching:" +actualText+ " not equals "+expectedText);
			return false;
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			logger.error("unable to compare the text: " + e.getMessage());
		}
		return false;
	}
	
	//Method to check if an element is displayed
//	public boolean isDisplayed(By by) {
//		
//		try {
//			waitForElementToBeVisible(by);
//			boolean isDisplayed = driver.findElement(by).isDisplayed();
//			if(isDisplayed) {
//				System.out.println("Element is visible");
//				return isDisplayed;
//			}else {
//				return isDisplayed;
//			}
//		} catch (Exception e) {
//			// TODO Auto-generated catch block
//			System.out.println("Element is not displayed: " + e.getMessage());
//			return false;
//		}
//		
//	}
	
	public boolean isDisplayed(By by) {
		try {
			waitForElementToBeVisible(by);
			return driver.findElement(by).isDisplayed();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			logger.error("Element is not displayed: " + e.getMessage());
			return false;
		}
	}
	
	// wait for the page to load
	public void waitForPageLoad(int timeOutInSec) {
		try {
			wait.withTimeout(Duration.ofSeconds(timeOutInSec)).until(WebDriver -> ((JavascriptExecutor)WebDriver)
					.executeScript("retun document.redayState").equals("complete"));
			logger.info("page loaded successfully");
		} catch (Exception e) {
			// TODO Auto-generated catch block
			logger.error("page did not load within "+ timeOutInSec +" secounds. Exception: "+ e.getMessage());
		}
	}
	
	//scroll to element
	public void scrollToElement(By by) {
		try {
			JavascriptExecutor js = (JavascriptExecutor)driver;
			WebElement element =driver.findElement(by);
			js.executeScript("arguments[0],scrollIntoView(true);", element);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			logger.error("unable to locate the element: " + e.getMessage());
		}
		
	}
	
	// wait for element to be visible
	private void waitForElementToBeVisible(By by) {
		try {
			wait.until(ExpectedConditions.visibilityOfElementLocated(by));
		} catch (Exception e) {
			logger.error("element is not visible: " + e.getMessage());
		}
	}

}
