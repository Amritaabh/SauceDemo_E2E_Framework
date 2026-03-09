package testcases;

import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;
import pageclass.CartPage;
import pageclass.CheckoutPage;
import pageclass.HomePage;
import pageclass.InventoryPage;

public class TC004_Checkout extends BaseClass{
		HomePage hp;
		InventoryPage ip;
		CartPage cp;
		CheckoutPage cop;
		
@Test
public void verifyCheckout() {
	hp= new HomePage(driver);
	ip= new InventoryPage(driver);
	cp= new CartPage(driver);
	cop= new CheckoutPage(driver);
	
	hp.fillUserCredentials();
	hp.clickLogin();
	logs.debug("User logged in");

	ip.addBackpack();
	ip.addRedTShirt();
	logs.debug("Products added to the cart");
	
	cp.clickCartLink();
	JavascriptExecutor js= (JavascriptExecutor)driver;
	js.executeScript("window.scrollBy(0,150);");
	
	cp.clickCheckout();
	js.executeScript("window.scrollBy(0,-150);");
	
	cop.fillCheckoutInformation();
	js.executeScript("window.scrollBy(0,150);");
	logs.debug("Checkout information added");
	
	cop.clickContinue();
	
	String expectedTitle= "Checkout: Overview";
	String actualTitle=cop.title.getText();
	Assert.assertEquals(actualTitle, expectedTitle);
	js.executeScript("window.scrollBy(0,150);");
	
	cop.clickFinish();
	
	Assert.assertTrue(cop.checkoutComplete.isDisplayed(), "Checkout did not complete successfully");
	logs.debug("TC004: Checkout flow validated");

}

	
}
