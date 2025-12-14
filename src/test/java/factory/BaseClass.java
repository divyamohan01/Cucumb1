package factory;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

//intialize driver, reusable methods, logger, properties, common elements

public class BaseClass {
	static WebDriver driver;
	static Properties p;
	static Logger logger;
	
	public static WebDriver driver_Initialization() {
		
		String execution_env = p.getProperty("env");
		//String os = p.getProperty("os").toLowerCase();
		
		String browser = p.getProperty("browser");
		switch(browser.toLowerCase()) {
		case "chrome": driver = new ChromeDriver(); 
		break;
		case "edge" : driver = new EdgeDriver(); break;
		case "firefox"  : driver = new FirefoxDriver(); break;
		default : System.out.println("Invalid browser");
		
		driver = null;
		
		
		}
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		return driver;
		
	}

	public static Properties getProperties() throws IOException {
		p = new Properties();
		FileReader file = new FileReader(".//src/test/resources//config.properties");
		p.load(file);
		return p;
	}
	
	public static WebDriver getdriver() {
		return driver;
		}
	
	public static Logger getLogger() {
		logger = LogManager.getLogger();
		return logger;
	}

	public static String random_Alphabets() {
		String randomalphabets = RandomStringUtils.randomAlphabetic(5);
		return randomalphabets;
	}
	
	public static String random_numberic() {
		String randomnumbers = RandomStringUtils.randomNumeric(4);
		return randomnumbers;
		
	}
}
