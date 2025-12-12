package utils.com;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import PageObjects.PageObjectManager;

public class TestContextSetup {
	
	public WebDriver driver;
//	WebDriverWait wait;
	public String landingPageprodcutName;
	public String offersPageProductName;
	public PageObjectManager pageObjectManager;
	public TestBase testBase;
	public GenericUtils genericUtils;
	//here constructor is created to initialize objects of other classes
	
	/*Why it sometimes fails (NullPointerException)

Your TestNG + Cucumber + PicoContainer setup injects TestContextSetup into Step Definitions.

PicoContainer doesn’t like constructors that throw checked exceptions (IOException in your case).

If the constructor throws an exception while reading the properties file, PicoContainer still creates an object, but driver ends up being null.

This causes driver.get(...) to throw NPE in your steps.

✅ So it’s not the equalsIgnoreCase that’s causing the null — that was just one minor fix. The real issue is exception handling in the constructor when PicoContainer is creating the object. */
	public TestContextSetup() {
		testBase = new TestBase();
		//initializeDriver(); // Moved to a separate method to handle IOException
	    try {
	        initializeDriver();
	    } catch (IOException e) {
	        e.printStackTrace();
	        throw new RuntimeException("Driver initialization failed");
	    }
	}
	
	public void initializeDriver() throws IOException {
        if(driver == null) {
		
		driver = testBase.WebDriverManager(); // Returns initialized driver
		pageObjectManager = new PageObjectManager(driver);
		genericUtils = new GenericUtils(driver);
	}
}
}
