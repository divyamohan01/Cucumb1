package stepDefinition;


import org.openqa.selenium.WebDriver;

import factory.BaseClass;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;
import pageObjects.HomePa;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;

public class HomePage {
	WebDriver driver;
	LoginPage lp;
	
	@Given("User navigate to Home Page")
	public void user_navigate_to_home_page() {
	   HomePa hp = new HomePa(BaseClass.getdriver());
	   hp.clickMyAccount();
	   hp.clickLogin();    
	}

	@When("User enters the valid username {string} and password {string}")
	public void user_enters_the_valid_username_and_password(String email, String password) {

		lp = new LoginPage(BaseClass.getdriver());
	    lp.setEmail(email);
	    lp.setPwd(password);
	    }

	@And("User able to click the login button")
	public void user_able_to_click_the_login_button() {
		lp.clickLogin();
	    }

	@Then("User redirected to my account page")
	public void user_redirected_the_my_account_page() {
		MyAccountPage accpage = new MyAccountPage(BaseClass.getdriver());
		boolean status = accpage.myAccpageConfirmation();
		Assert.assertEquals(status, true);
	    
	}


}
