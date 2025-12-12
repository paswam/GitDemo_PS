package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckOutPage {
	
	public WebDriver driver;

//constructor

	public CheckOutPage(WebDriver driver) {
		this.driver=driver;
	}
	//locators here we are writing so in future if there is any change in locators we can change here only
	By cartBag = By.cssSelector("img[alt='Cart']");
	By proceedToCheckoutBtn = By.xpath("//button[contains(text(),'PROCEED TO CHECKOUT')]");
	By promoBtn = By.cssSelector(".promoBtn");
	By placeOrderBtn = By.xpath("//*[contains(text(),'Place Order')]");
	
	//method to proceed to checkout
	
	public void proceedToCheckoutItems() {
		driver.findElement(cartBag).click();
		driver.findElement(proceedToCheckoutBtn).click();
	}
	
	//boolean method to verify promo code button is displayed
	public Boolean verifypromoBtn() {
		return driver.findElement(promoBtn).isDisplayed();
		
	}
	//method to place order and boolean method to verify place order button is displayed
	public Boolean verifyplaceOrderBtn() {
		 return driver.findElement(placeOrderBtn).isDisplayed();
	}
}
