package testcases;


import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;
import pageclass.HomePage;

public class TC001_UserLogin extends BaseClass {
	
	HomePage hp;
	
	@Test
	
	public void verifyUserLogin() {
		
		hp= new HomePage(driver);
		
		hp.fillUserCredentials();
		hp.clickLogin();
		
		Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html", "Login failed- user not redirected to Inventory page");
		logs.debug("TC001: Login flow validated");
	}
	
	

}
