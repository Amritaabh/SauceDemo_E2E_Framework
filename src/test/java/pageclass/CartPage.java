package pageclass;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class CartPage extends BasePage {
	
	public CartPage(WebDriver driver) {
		super(driver);
}
	
	@FindBy(xpath="//a[@class='shopping_cart_link']")
	public WebElement cartLink;
	
	@FindBy(xpath="//span[@class='shopping_cart_badge'and text()='2']")
	public WebElement cartBadge;
	
	@FindBy(xpath="//div[@class='inventory_item_name'and text()='Sauce Labs Backpack']")
	public WebElement cartBackpack;
	
	@FindBy(xpath="//div[@class='inventory_item_name'and text()='Test.allTheThings() T-Shirt (Red)']")
	public WebElement cartRedTShirt;
	
	@FindBy(xpath="//span[text()='Your Cart']")
	public WebElement cartTitle;
	
	@FindBy(id= "checkout")
	public WebElement checkoutButton;
	
	@FindBy(id= "react-burger-menu-btn")
	public WebElement menuButton;
	
	@FindBy(id= "logout_sidebar_link")
	public WebElement logoutButton;
	
	
	
	JavascriptExecutor js= (JavascriptExecutor) driver;
	
	public void clickCartLink() {
		js.executeScript("window.scrollBy(0,-200);");
		cartLink.click();
	}
	
	public boolean cartBagdeDisplayed() {
		return cartBadge.isDisplayed();
	}
	
	public void clickCheckout() {
		checkoutButton.click();
	}
	
	
	public void clickMenuButton() {
		menuButton.click();
	}
	public void clickLogout() {
		logoutButton.click();
	}
}
