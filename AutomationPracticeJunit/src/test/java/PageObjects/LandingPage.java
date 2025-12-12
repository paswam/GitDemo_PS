package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LandingPage {
	
	public WebDriver driver;

//constructor

	public LandingPage(WebDriver driver) {
		this.driver=driver;
	}
	//locators here we are writing so in future if there is any change in locators we can change here only
	By search = By.xpath("//input[@type='search']");
	By productName = By.cssSelector("h4.product-name");
	By topDeals = By.linkText("Top Deals");
	By increment = By.cssSelector("a.increment");
	By addToCart = By.xpath("//button[contains(text(),'ADD TO CART')]");

	//methods to perform actions on locators
	
	public void searchItem(String name) {
		
		 driver.findElement(search).sendKeys(name);
	}
	
	public void incrementQuantity(int quantity) {
		int i= quantity-1; //as by default quantity is 1 so we need to click n-1 times
		while(i>0) {
			driver.findElement(increment).click();
			i--;
		}
		
	}
	public void addToCart() {
		driver.findElement(addToCart).click();
	}
	public void getSearchText() {
		driver.findElement(search).getText();
	}
	
	public String getProductName() {
		return 	driver.findElement(productName).getText();
		
	}

	public void selectTopDealsPage() {
		driver.findElement(topDeals).click();
	}

	public String getTitleLandingPage() {
		return driver.getTitle();
		
	}
	
	
}
