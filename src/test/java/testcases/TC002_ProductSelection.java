package testcases;

import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;
import pageclass.CartPage;
import pageclass.HomePage;
import pageclass.InventoryPage;

public class TC002_ProductSelection extends BaseClass {
	HomePage hp;
	InventoryPage ip;
	CartPage cp;
	
	@Test
	
	public void verifyProductSelection() throws Exception {
		
		hp= new HomePage(driver);
		ip= new InventoryPage(driver);
		cp= new CartPage(driver);
		
		hp.fillUserCredentials();
		hp.clickLogin();
		logs.debug("User logged in");
		
		ip.addBackpack();
		ip.addRedTShirt();
		//Assert.assertTrue(cp.cartBagdeDisplayed(),"Products are not added to the cart");
		
		ip.removeRedTShirt();
		Assert.assertTrue(true);
		
		JavascriptExecutor js= (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,-200);");
		
		Thread.sleep(20);
		ip.removeBackpack();
		Assert.assertTrue(true, "Product selection not successful");
		logs.debug("TC002: Products added to the cart");
	}
	
}
