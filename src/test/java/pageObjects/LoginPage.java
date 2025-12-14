package pageObjects;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {
	
	public LoginPage(WebDriver driver) {
		super(driver);
	}
	
	
	@FindBy(id="input-email") WebElement txt_email;
	
	@FindBy(id="input-password") WebElement txt_password;
	
	@FindBy(xpath="//*[@value='Login']") WebElement btn_login;
	
	//Action methods
	
	public void setEmail(String email) {
		txt_email.sendKeys(email);
	}	
	public void setPwd(String password) {
		txt_password.sendKeys(password);
		}

	public void clickLogin() {
		//btn_login.click();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click()", btn_login);
		
	}

}
