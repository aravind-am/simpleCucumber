package stepDefinitions;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;

import base.BaseDriver;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import pages.LoginPage;
import utils.ConfigReader;
import utils.LoggerUtil;

public class loginSteps {
	
	private static WebDriver driver = BaseDriver.getDriver();
	private static final Logger logger = LoggerUtil.getLogger(loginSteps.class);
	
	
	@Given("user launches testing website")
	public void user_launches_testing_website() {
		logger.info("Launching the AUT");
		driver.get(ConfigReader.getConfig("AUT_1").toString());
	}
	@And("user clicks login button")
	public void user_clicks_login_button() {
		logger.info("Clicking the Login Button");
	}
	@Then("user should see landingpage")
	public void user_should_see_landingpage() {
		
	}
	@And("user enters valid {string} and {string}")
	public void user_enters_valid(String username, String password) {
	    LoginPage lp = new LoginPage(driver);
	    lp.login(username, password);
	}

}
