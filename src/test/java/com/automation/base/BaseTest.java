package com.automation.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.automation.config.ConfigReader;
import com.automation.constants.AppConstants;
import com.automation.driver.DriverFactory;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
	
	protected WebDriver driver;
	
	
	@BeforeMethod
	public void setup() {
		
		driver = DriverFactory.initializeDriver();
		driver.get(ConfigReader.getProperty("base.url"));
				
	}
	
	
	
	@AfterMethod
	public void tearDown() {
		
		if(driver!=null) {
			driver.quit();
		}
		
	}
	
	

}
