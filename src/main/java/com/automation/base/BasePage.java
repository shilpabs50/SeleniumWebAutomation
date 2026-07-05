package com.automation.base;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BasePage {
	
	
	protected WebDriver driver;
	
	public BasePage(WebDriver driver) {
		
		this.driver = driver;
	}
	
	
	protected void click(By locator) {
		
		driver.findElement(locator).click();
	}
	
	
	
	protected void type(By locator,String text) {
		
		driver.findElement(locator).sendKeys(text);
	}
	
	
	protected String getText(By locator) {
		
		return driver.findElement(locator).getText();
	}
	
		
	protected boolean isDisplayed(By locator) {
		
		return driver.findElement(locator).isDisplayed();
	}

	protected void clear(By locator) {
		
		 driver.findElement(locator).clear();
	}
	
	
	protected String getPageTitle(String url) {
		
		 return driver.getTitle();
	
	}


	protected void navigateTo(String url) {
		
		 driver.get(url);
		 
	}
	
	protected String getCurrentUrl() {
		
		return driver.getCurrentUrl();
		 
	}
	
	
	}




















