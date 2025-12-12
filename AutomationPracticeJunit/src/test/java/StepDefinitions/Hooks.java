package StepDefinitions;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Scenario;
import utils.com.TestContextSetup;

public class Hooks {
	TestContextSetup testContextSetup;
	
	public Hooks(TestContextSetup testContextSetup) {
		this.testContextSetup=testContextSetup;
		
	}
	
	@After
	public void AfterScenario() throws IOException {
		
		testContextSetup.testBase.WebDriverManager().quit();
	
	}
	
	@AfterStep
	public void AddScreenshot(Scenario scenario) throws IOException {
		//System.out.println("Inside AfterStep");
		WebDriver driver= testContextSetup.testBase.WebDriverManager();
		if(scenario.isFailed()) {
			//screenshot
			File sourcePath = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			//FileUtils used to read file and convert to byte array and byte array is attached to report
			byte[] fileContent = FileUtils.readFileToByteArray(sourcePath);
			scenario.attach(fileContent, "img/png", "image");
		}
	}

}
