package com.orangehrm.base;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.orangehrm.actiondriver.ActionDriver;
import com.orangehrm.utilities.LoggerManager;

public class BaseClass {

	protected static Properties prop;
	protected static WebDriver driver;
	private static ActionDriver actionDriver;
	public static final Logger logger = LoggerManager.getLogger(BaseClass.class);
	
	
	@BeforeSuite
	// Load the configuration file
	public void loadConfig() throws IOException{
		
				prop = new Properties();
				FileInputStream fis = new FileInputStream("src/main/resources/config.properties");
				prop.load(fis);
				logger.info("config.properties file loaded");
	}

	// Intitialize the WebDriver based on browser defined in config.properties file
	private void launchBrowser() {
				String browser = prop.getProperty("browser");
				if (browser.equalsIgnoreCase("chrome")) {
					driver = new ChromeDriver();
					logger.info("ChromeDriver instance created");

				} else if (browser.equalsIgnoreCase("firefox")) {
					driver = new FirefoxDriver();
					logger.info("FirefoxDriver instance created");

				} else if (browser.equalsIgnoreCase("edge")) {
					driver = new EdgeDriver();
					logger.info("EdgeDriver instance created");
				} else {
					throw new IllegalArgumentException("Browser not supported:" + browser);
				}
	}
	
	// configure browser setting
	private void configureBrowser() {

		// Implicit Wait
		int implicitWait = Integer.parseInt(prop.getProperty("implicitwait"));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));

		// maximize the browser
		driver.manage().window().maximize();

		// Navigate to URL
		try {
			driver.get(prop.getProperty("url"));
		} catch (Exception e) {
			// TODO Auto-generated catch block
			System.out.println("Failed to Navigate to the URL:" + e.getMessage());
		}
	}
	
	
	@BeforeMethod
	public void setup() throws IOException {
		
		System.out.println("setting up WebDriver for:" + this.getClass().getSimpleName());
		loadConfig();
		launchBrowser();
		configureBrowser();
		staticWait(3);
		
		logger.info("Webdriver intitilized and browser maximized");
		logger.trace("Trace Message");
		logger.error("error Message");
		logger.debug("Debug message");
		logger.fatal("fatal message");
		logger.warn("warn message");
		
 //Initialize the actionDriver only once
		if(actionDriver ==null) {
			actionDriver = new ActionDriver(driver);
			System.out.println("ActionDriver instance is created.");
		}

	}
	@AfterMethod
	public void tearDown() {
		if(driver!=null) {
			try {
				driver.quit();
			} catch (Exception e) {
				// TODO Auto-generated catch block
				System.out.println("unable to quit the driver:"+e.getMessage());
			}
		}
		logger.info("WebDriver instance is closed.");
		driver=null;
		actionDriver=null;
	}
	
	
	// Driver setter method
		public void setDriver(WebDriver driver) {
			this.driver= driver;
		}
/*	
	
	//Driver getter method
	public WebDriver getDriver() {
		return driver;
	}
	

*/	
		
		// Getter method for prop
		public static Properties getProp() {
			return  prop;
		}
		// Getter Method for WebDriver
		public static WebDriver getDriver() {
			if(driver==null) {
				System.out.println("Webdriver is not initialized");
				throw new IllegalStateException("Webdriver is not initialized");
			}
			return driver; 
			
		}
		
		// Getter Method for ActionDriver
		public static ActionDriver getActionDriver() {
			if(actionDriver==null) {
				System.out.println("Webdriver is not initialized");
				throw new IllegalStateException("Webdriver is not initialized");
			}
			return actionDriver; 
			
		}
		
		
	//Static wait for pause
	public void staticWait(int secounds) {
		LockSupport.parkNanos(TimeUnit.SECONDS.toNanos(secounds));
	}
}
