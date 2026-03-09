package testcases;


import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import base.BaseClass;
import pageclass.CartPage;
import pageclass.HomePage;
import pageclass.InventoryPage;

public class TC005_Logout extends BaseClass {
	HomePage hp;
	InventoryPage ip;
	CartPage cp;
	
	@Test
	public void verifyLogout() {
	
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
		
		cp.clickMenuButton();
		logs.debug("Clicked on Hamburger Menu");
		WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(cp.logoutButton));
		
		cp.clickLogout();
		logs.debug("TC005: User logged out successfully");
	}
		
		
}
