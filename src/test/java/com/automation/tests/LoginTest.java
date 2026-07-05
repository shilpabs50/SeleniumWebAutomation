package com.automation.tests;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.automation.base.BaseTest;
import com.automation.pages.LoginPage;

public class LoginTest extends BaseTest {

	
	@Test
	public void verifyValidLogin() {
		
		LoginPage loginPage = new LoginPage(driver);
		
		loginPage.login("standard_user", "secret_sauce");
		
		Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));
		
	}
	
	
	
	
	
	
	
}
