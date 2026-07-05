package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.automation.base.BasePage;

public class LoginPage extends BasePage {
	
	//private WebDriver driver;
	
	
	//Locators
	  private By txtUsername = By.id("user-name");
	  private By txtPassword  = By.id("password");
	  private By btnlogin  = By.id("login-button");
	  
	  
	  public LoginPage(WebDriver driver) {		  
		  super(driver);		  
	  }
	
	
	  //Business action
	  public void login(String user, String pass){
		  
		  type(txtUsername,user);
		  type(txtPassword,pass);
		  click(btnlogin);

		
	  }
	

}
