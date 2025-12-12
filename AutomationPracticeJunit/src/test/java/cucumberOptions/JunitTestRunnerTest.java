package cucumberOptions;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features="src/test/java/Feature",glue="StepDefinitions",
monochrome=true,tags="@CheckOutPage or @OffersPage",
plugin= {"html:target/cucumber-reports.html",
		"json:target/cucumber.json","com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
		"rerun:target/failed_scenarios.txt"})
	
public class JunitTestRunnerTest{
	

}
