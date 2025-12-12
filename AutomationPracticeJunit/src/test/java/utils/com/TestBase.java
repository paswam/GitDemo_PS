package utils.com;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class TestBase {
	
	public WebDriver driver;
	
	
	
	//method to initialize WebDriver and launch application
	public WebDriver WebDriverManager() throws IOException {
		
		FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"/src//test//resources//global.properties");
		//it helps to read data from properties file
		Properties prop = new Properties();
		prop.load(fis);
		String url = prop.getProperty("QAurl");
		String browser_properties = prop.getProperty("browser");
		String browser_maven= System.getProperty("browser"); // using maven command line parameter
		//result = testCondition ? value1 : value2 --> java ternary operator
		
		String browser = browser_maven!=null ? browser_maven :browser_properties;
		if(driver == null) {
			if(browser.equalsIgnoreCase("chrome")) {
		   driver = new ChromeDriver();
		 //  driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
//		   driver.manage().deleteAllCookies();
//		   driver.manage().window().maximize();
		  // driver.manage().window().fullscreen();
		}
			else if(browser.equalsIgnoreCase("firefox")) {
				//code for firefox
				driver = new FirefoxDriver();
			}
			else if(browser.equalsIgnoreCase("edge")) {
				
				//code for edge
				driver = new EdgeDriver();
			}
			driver.manage().deleteAllCookies();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.get(url);
		   }
		   return driver;
	}

}
