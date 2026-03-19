package stepDefinitions;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import base.BaseDriver;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.crickbuzz;

public class crickbuzzSteps {
	private static WebDriver driver = BaseDriver.getDriver();
	crickbuzz cb = new crickbuzz(driver);
	@Given("I launch Crickbuzz")
	public void I_launch_crickbuzz() {
		driver.navigate().to("https://www.cricbuzz.com/");
	}
	
	@When("I go to teams")
	public void I_go_to_teams() {
		cb.hover_Teams();
	}
	
	@When("I select India")
	public void I_select_India() {
		cb.ClickIndia();
	}
	
	@Then("I click Stats")
	public void I_click_stats() {
		cb.openStatsforIndia();
		Assert.assertEquals(driver.getCurrentUrl(),"https://www.cricbuzz.com/cricket-team/india/2/stats");
	}
}
