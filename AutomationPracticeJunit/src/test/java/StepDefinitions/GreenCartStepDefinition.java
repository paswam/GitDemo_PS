package StepDefinitions;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class GreenCartStepDefinition {

//	WebDriver driver;
//	String landingPageprodcutName;
//	String offerPageProductName;
//	WebDriverWait wait;
//	 
//@Given("User is on GreenCart Landing Page")
//public void user_is_on_green_cart_landing_page() {
//   driver = new ChromeDriver();
//   driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
//   driver.manage().deleteAllCookies();
//   driver.manage().window().maximize();
//  // driver.manage().window().fullscreen();
//   
//   
//}
//@When("user searched with ShortName {string} and extracted actual name of product")
//public void user_searched_with_short_name_and_extracted_actual_name_of_product(String shortName) throws InterruptedException {
//    driver.findElement(By.xpath("//input[@type='search']")).sendKeys(shortName);
//    wait = new WebDriverWait(driver,Duration.ofSeconds(60));
//    //wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h4.product-name")));
//    
//    wait.until(ExpectedConditions.textToBePresentInElementLocated(By.cssSelector("h4.product-name"), shortName));
// //   Thread.sleep(2000);
//   landingPageprodcutName= driver.findElement(By.cssSelector("h4.product-name")).getText().split("-")[0].trim();
//   System.out.println(landingPageprodcutName +" is extracted from the application");
//}
//@Then("user searched for {string} shortname in offers page")
//public void user_searched_for_shortname_in_offers_page(String shortName) throws InterruptedException {
//	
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
//}
//
//@Then("validate the product name in offers page matches with landing page")
//public void validate_the_product_name_in_offers_page_matches_with_landing_page() {
//	Assert.assertEquals(landingPageprodcutName, offerPageProductName);
//
//}
}
