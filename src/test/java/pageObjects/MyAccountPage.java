package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountPage extends BasePage{

	//constructor, loactors, action methods
	
	public MyAccountPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath="//h2[text()='My Account']") WebElement msgMyAccount;
	
	public boolean myAccpageConfirmation() {
		try {
		return(msgMyAccount.isDisplayed());
	}
		catch(Exception e) {
			return false;
		}
		
	}
	
	
}
