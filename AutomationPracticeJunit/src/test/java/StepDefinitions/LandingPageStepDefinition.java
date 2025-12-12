package StepDefinitions;

import java.io.IOException;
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
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utils.com.TestContextSetup;

public class LandingPageStepDefinition {

	String landingPageprodcutName;
	String offerPageProductName;
	WebDriverWait wait;
	TestContextSetup testContextSetup;
	LandingPage landingPage;
	//constructor
	public LandingPageStepDefinition(TestContextSetup testContextSetup) throws IOException {
	
		this.testContextSetup=testContextSetup;
		  this.testContextSetup.initializeDriver(); // Initialize the driver here
		  //initializing landing page object as it is used in multiple methods and constructor is best place to aviod code duplication
		  this.landingPage = testContextSetup.pageObjectManager.getLandingPage();
	}
@Given("User is on GreenCart Landing Page")
public void user_is_on_green_cart_landing_page() {
//   testContextSetup.driver = new ChromeDriver();
//   driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
//   driver.manage().deleteAllCookies();
//   driver.manage().window().maximize();
//  // driver.manage().window().fullscreen();
   //***********moved to TestBase class to avoid multiple browser instances**********
//   testContextSetup.driver = new ChromeDriver();
//   testContextSetup.driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
//   testContextSetup.driver.manage().deleteAllCookies();
//   testContextSetup.driver.manage().window().maximize();
  // driver.manage().window().fullscreen();
	Assert.assertTrue(landingPage.getTitleLandingPage().contains("GreenKart"));

}
//making it as dynamic 
//@When("user searched with ShortName {string} and extracted actual name of product")
@When("^user searched with ShortName (.+) and extracted actual name of product$")
public void user_searched_with_short_name_and_extracted_actual_name_of_product(String shortName) throws InterruptedException {
//    driver.findElement(By.xpath("//input[@type='search']")).sendKeys(shortName);
//    wait = new WebDriverWait(driver,Duration.ofSeconds(60));
//    //wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h4.product-name")));
//    
//    wait.until(ExpectedConditions.textToBePresentInElementLocated(By.cssSelector("h4.product-name"), shortName));
// //   Thread.sleep(2000);
//   landingPageprodcutName= driver.findElement(By.cssSelector("h4.product-name")).getText().split("-")[0].trim();
//   System.out.println(landingPageprodcutName +" is extracted from the application");
//	LandingPage landingPage = new LandingPage(testContextSetup.driver);
	//LandingPage landingPage = testContextSetup.pageObjectManager.getLandingPage(); --> moved to constructor

	landingPage.searchItem(shortName);
	    wait = new WebDriverWait(testContextSetup.driver,Duration.ofSeconds(60));
	    //wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h4.product-name")));
	    
	 //   wait.until(ExpectedConditions.textToBePresentInElementLocated(By.cssSelector("h4.product-name"), shortName));
	 //   Thread.sleep(2000);
	    wait.until(ExpectedConditions.textToBePresentInElementLocated(By.cssSelector("h4.product-name"), shortName));
	    testContextSetup.landingPageprodcutName=  landingPage.getProductName().split("-")[0].trim();
	   System.out.println(testContextSetup.landingPageprodcutName +" is extracted from the application");
}

@When("user added {string} items of the selected product to the cart")
public void user_added_items_of_the_selected_product_to_the_cart(String quantity) {
   
	landingPage.incrementQuantity(Integer.parseInt(quantity)); //converting string to integer
	landingPage.addToCart();
}
}
