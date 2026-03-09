package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;
import pageclass.CartPage;
import pageclass.HomePage;
import pageclass.InventoryPage;

public class TC003_CartValidation extends BaseClass{
	HomePage hp;
	InventoryPage ip;
	CartPage cp;
	
	@Test
	public void verifyCartItems() throws Exception {
		
		hp= new HomePage(driver);
		ip= new InventoryPage(driver);
		cp= new CartPage(driver);
		
		hp.fillUserCredentials();
		hp.clickLogin();
		logs.debug("User logged in");
		
		ip.addBackpack();
		ip.addRedTShirt();
		logs.debug("Products added to the cart");
		
		cp.clickCartLink();
		logs.debug(cp.cartTitle.getText());
		Assert.assertTrue(cp.cartTitle.isDisplayed(),"User did not click Cart link");
		
		String expectedText_backpack= "Sauce Labs Backpack";
		String actualText_backpack= cp.cartBackpack.getText();
		Assert.assertEquals(actualText_backpack, expectedText_backpack);
		logs.debug("Backpack added to the cart");
		Thread.sleep(20);
		
		String expectedText_redTShirt= "Test.allTheThings() T-Shirt (Red)";
		String actualText_redTShirt= cp.cartRedTShirt.getText();
		Assert.assertEquals(actualText_redTShirt, expectedText_redTShirt);
		logs.debug("Red TShirt added to the cart");
		
		cp.clickCheckout();
		
		logs.debug("Current url is: " +driver.getCurrentUrl());
		
		logs.debug("TC003: Add to Cart flow validated");
	}
	
}
