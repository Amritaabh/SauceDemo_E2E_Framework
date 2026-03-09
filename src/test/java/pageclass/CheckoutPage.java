package pageclass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class CheckoutPage extends BasePage{
	
	public CheckoutPage(WebDriver driver) {
		super(driver);
	}
		
	@FindBy(id= "first-name")
	public WebElement firstName;
	
	@FindBy(id= "last-name")
	public WebElement lastName;
	
	@FindBy(id= "postal-code")
	public WebElement postalCode;
	
	@FindBy(xpath="//input[@value='Continue']")
	public WebElement continueButton;
	
	@FindBy(xpath="//span[text()='Checkout: Overview']")
	public WebElement title;
	
	@FindBy(id= "finish")
	public WebElement finishButton;
	
	@FindBy(xpath="//span[text()='Checkout: Complete!']")
	public WebElement checkoutComplete;
	
	
	public void fillCheckoutInformation() {
		firstName.sendKeys("Test");
		lastName.sendKeys("User");
		postalCode.sendKeys("27519");
		
	}
	
	public void clickContinue() {
		continueButton.click();
	}
	
	public void clickFinish() {
		finishButton.click();
	}

}
