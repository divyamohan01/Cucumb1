package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

public class HomePa extends BasePage {
	
	
	public HomePa(WebDriver driver) {
		super(driver); //super keyword is used to invoke immediatae parent class variable/methods/consturctor
		
	}
	
	//Locators
	
	@FindBy(xpath="//span[text() ='My Account']")
	WebElement link_myaccount;

	@FindBy(xpath="//a[text() = 'Register']")
	WebElement link_Register;
	
	@FindBy(xpath="//a[text()= 'Login']") WebElement link_Login;
	//Action methods
	
	
	@FindBy(xpath="//a[text()='Desktops']")
	WebElement ele_Desktop;
	
	@FindBy(xpath="//a[text()='Show AllDesktops']")
	WebElement ele_ShowDesktop;
	
	public void clickMyAccount() {
		link_myaccount.click();
	}
	
	public void clickRegister() {
		link_Register.click();
	}
	
	public void clickLogin() {
		link_Login.click();
	}
	
	public void clickDesktop() {
		Actions a = new Actions(driver);
		a.moveToElement(ele_Desktop).perform();
		//webwait(10, ele_Desktop);
			
	}


}
