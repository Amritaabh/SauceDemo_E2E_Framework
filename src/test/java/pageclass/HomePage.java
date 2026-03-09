package pageclass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class HomePage extends BasePage {
	
	public HomePage(WebDriver driver) {
		super(driver);
		}
	
	
	@FindBy(id= "user-name")
	public WebElement uname;
	
	@FindBy(id= "password")
	public WebElement password;
	
	public void fillUserCredentials() {
		uname.sendKeys("standard_user");
		password.sendKeys("secret_sauce");
	}
	
	@FindBy(id= "login-button")
	public WebElement login;
	
	public void clickLogin() {
		login.click();
	}
	
}
