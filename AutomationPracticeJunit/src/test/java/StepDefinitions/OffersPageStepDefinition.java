package StepDefinitions;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import PageObjects.LandingPage;
import PageObjects.OffersPage;
import PageObjects.PageObjectManager;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utils.com.TestContextSetup;

public class OffersPageStepDefinition {

	//WebDriver driver;
//	String landingPageprodcutName;
//	String offerPageProductName;
	WebDriverWait wait;
	TestContextSetup testContextSetup;
	OffersPage offersPage;
	PageObjectManager pageObjectManager;
	//constructor
	public OffersPageStepDefinition(TestContextSetup testContextSetup) {
	
		this.testContextSetup=testContextSetup;
	}
	//Single Responsibility Principle
	//Loosely Coupled
	//Factory design pattern
	//making it as dynamic because of parameterization
//@Then("user searched for {string} shortname in offers page")
@Then("^user searched for (.+) shortname in offers page$")
public void user_searched_for_shortname_in_offers_page(String shortName) throws InterruptedException {
	
//	driver.findElement(By.linkText("Top Deals")).click();
//	Set<String> s1 = driver.getWindowHandles();
//	Iterator<String> i1 = s1.iterator();
//	String parentWindow = i1.next();
//	String childWindow = i1.next();
//	driver.switchTo().window(childWindow);
//    driver.findElement(By.xpath("//input[@type='search']")).sendKeys(shortName);
//    Thread.sleep(2000);
//    offerPageProductName =driver.findElement(By.cssSelector("tr td:nth-child(1)")).getText();
//    System.out.println(offerPageProductName+"is extracted from the application");
    
    
	switchToOffersPage();
	//testContextSetup.driver.findElement(By.xpath("//input[@type='search']")).sendKeys(shortName);

	
	//OffersPage offersPage = new OffersPage(testContextSetup.driver);
	offersPage = testContextSetup.pageObjectManager.offersPage();

	offersPage.searchItem(shortName);
    Thread.sleep(2000);
   // testContextSetup.offerPageProductName = offersPage.offerPageProductName();
    testContextSetup.offersPageProductName = offersPage.offerPageProductName();
    System.out.println(testContextSetup.offersPageProductName+"is extracted from the application");
}
public void switchToOffersPage() {
	//testContextSetup.driver.findElement(By.linkText("Top Deals")).click();
//	pageObjectManager = new PageObjectManager(testContextSetup.driver);
	LandingPage landingPage = testContextSetup.pageObjectManager.getLandingPage();
//	offersPage.selectTopDealsPage();
	testContextSetup.pageObjectManager.getLandingPage().selectTopDealsPage();

//	Set<String> s1 = testContextSetup.driver.getWindowHandles();
//	Iterator<String> i1 = s1.iterator();
//	String parentWindow = i1.next();
//	String childWindow = i1.next();
//	testContextSetup.driver.switchTo().window(childWindow);
//	moving this to generic utils
	testContextSetup.genericUtils.switchToChildWindow();
}
@Then("validate the product name in offers page matches with landing page")
public void validate_the_product_name_in_offers_page_matches_with_landing_page() {
	Assert.assertEquals(testContextSetup.landingPageprodcutName, testContextSetup.offersPageProductName);

}
}
