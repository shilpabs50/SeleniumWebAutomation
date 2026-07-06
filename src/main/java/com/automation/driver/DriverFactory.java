package com.automation.driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.automation.config.ConfigReader;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverFactory {
	
	//SRP Single Responsibility Principle
	
	public static WebDriver initializeDriver() {
		
		WebDriverManager.chromedriver().setup();
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		String browser = ConfigReader.getProperty("browser");
		System.out.println("Browser currently used: "+browser);
		
		return driver;
		
		
	}

}
