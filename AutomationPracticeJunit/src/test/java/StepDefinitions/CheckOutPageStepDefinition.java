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
import PageObjects.CheckOutPage;
import PageObjects.LandingPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utils.com.TestContextSetup;

public class CheckOutPageStepDefinition {

	WebDriverWait wait;
	TestContextSetup testContextSetup;
	public CheckOutPage checkoutPage;
	//constructor
	public CheckOutPageStepDefinition(TestContextSetup testContextSetup) throws IOException {
	
		this.testContextSetup=testContextSetup;
		//initializing checkout page object as it is used in multiple methods and constructor is best place to aviod code duplication
		this.checkoutPage = testContextSetup.pageObjectManager.getcheckOutPage();
	}
	


	@Then("user has ability to enter the promo code and place the order")
	public void user_has_ability_to_enter_the_promo_code_and_place_the_order() {
	 
		//checkoutPage = testContextSetup.pageObjectManager.getcheckOutPage();
		Assert.assertTrue(checkoutPage.verifypromoBtn());
		Assert.assertTrue(checkoutPage.verifyplaceOrderBtn());
	}

	@Then("^user proceeds to checkout and validate the (.+) items are displayed in checkout page$")
	public void user_proceeds_to_checkout_and_validate_the_tom_items_are_displayed_in_checkout_page(String name) throws InterruptedException {
		
		checkoutPage.proceedToCheckoutItems();
	//	Thread.sleep(2000);
	   
	}

}
