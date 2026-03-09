package pageclass;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class InventoryPage extends BasePage {
	
	public InventoryPage(WebDriver driver) {
		super(driver);
		}

	
	@FindBy(id="add-to-cart-sauce-labs-backpack")
	private WebElement addBackpack;
	
	@FindBy(id= "add-to-cart-test.allthethings()-t-shirt-(red)")
	private WebElement addTShirt;
	
	@FindBy(id= "remove-sauce-labs-backpack")
	public WebElement removeBackpack;
	
	@FindBy(id= "remove-test.allthethings()-t-shirt-(red)")
	public WebElement removeRedTShirt;
	
	JavascriptExecutor js= (JavascriptExecutor) driver;
	
	public void addBackpack() {
			addBackpack.click();
		}
		
		
	public void addRedTShirt() {
		js.executeScript("window.scrollBy(0,150);");
		addTShirt.click();
	
	}
	
	public boolean removeBackpack() {
		return removeBackpack.isDisplayed();
	}
	
	public boolean removeRedTShirt() {
		js.executeScript("window.scrollBy(0,150);");
		return removeRedTShirt.isDisplayed();
	}

}

