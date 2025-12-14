package stepDefinition;

import java.io.IOException;
import java.util.Properties;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import factory.BaseClass;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeStep;
import io.cucumber.java.Scenario;

public class Hooks {
	
	WebDriver driver;
	Properties p;
	Logger logs;
	
	@Before
	public void setup() throws IOException {
		WebDriver driver = BaseClass.driver_Initialization();
		p = BaseClass.getProperties();
		driver.get(p.getProperty("appURL"));
		driver.manage().window().maximize();
		
	}
	
	@After
	public void tearDown() {
		driver.quit();
	}
	
	@BeforeStep
	public void logger() {
		
		logs = BaseClass.getLogger();
		logs.debug("... Step execution started....");
		
		
	}
	
	@AfterStep
	public void addScreenshot(Scenario scenario) {
		
		try {
			if(scenario.isFailed()) {
				TakesScreenshot ts = (TakesScreenshot) driver;
				byte[] screenshot = ts.getScreenshotAs(OutputType.BYTES);
				scenario.attach(screenshot, "image/png", scenario.getName());
				
				
			}
		} catch (Exception e) {
			
			e.printStackTrace();
		}
		
		
		
	}

}
