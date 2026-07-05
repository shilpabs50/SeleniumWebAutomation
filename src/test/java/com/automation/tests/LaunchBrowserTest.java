package com.automation.tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LaunchBrowserTest {
	
	public static void main(String[] args) {
		
		//to configure chromedriver automatically
		WebDriverManager.chromedriver().setup();
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.saucedemo.com");	
		
		String actualTitle = driver.getTitle();
		System.out.println(driver.getTitle());
		
		String expectedTitle = "Swag Labs";
		
		if(actualTitle.equals(expectedTitle)) 	
			System.out.println("Title assertion passed");		
		
		else
			System.out.println("Title assertion failed");
		
		driver.quit();
		
		
		
	}
	

}
