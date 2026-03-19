package hooks;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;


import base.BaseDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import utils.LoggerUtil;

public class Hooks {
	private static WebDriver driver;
	private static final Logger logger = LoggerUtil.getLogger(Hooks.class);

	@Before
	public void setup() {
		logger.info("<===========Session Started===============>");
		BaseDriver.launchDriver();
		driver=BaseDriver.getDriver();
	}
	@After
	public void tearDown(Scenario scenario) {
		logger.info("Closing Browser");
		if(scenario.isFailed()) {
			logger.atError().log("Taking Screenshot of the failed step");
		String Base64screenshot = ((TakesScreenshot)driver).getScreenshotAs(OutputType.BASE64);
			scenario.attach(Base64screenshot, "image/png", "Failed Screenshot");
		}
		BaseDriver.driverQuit();
		
	}
	
	
}
