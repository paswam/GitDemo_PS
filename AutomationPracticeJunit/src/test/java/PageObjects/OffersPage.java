package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OffersPage {
	
	public WebDriver driver;
	public OffersPage(WebDriver driver) {
		this.driver=driver;
	}

//locators here we are writing so in future if there is any change in locators we can change
	//here only and making them private so that they cannot be accessed outside this class
	private By search = By.xpath("//input[@type='search']");
	private By productName = By.cssSelector("h4.product-name");
	private By offerPageProductName = By.cssSelector("tr td:nth-child(1)");
	
	By topDeals = By.linkText("Top Deals");
	
	public void searchItem(String name) {
		
		 driver.findElement(search).sendKeys(name);
	}
	
	public void getSearchText() {
		driver.findElement(search).getText();
	}
	
	public String getProductName() {
		return 	driver.findElement(productName).getText();
		
	}
	public String offerPageProductName() {
		return driver.findElement(offerPageProductName).getText();
	}
	
	public void selectTopDealsPage() {
		driver.findElement(topDeals).click();
	}
}
