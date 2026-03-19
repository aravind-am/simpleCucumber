package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BasePage;

public class crickbuzz extends BasePage{
	WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(10));
	public crickbuzz(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//a[text()='Teams']")
	WebElement heading_teams;
	
	@FindBy(xpath="//*[text()='India']")
	WebElement cat_India;
	
	@FindBy(xpath="//a[text()='Stats']")
	WebElement link_stats;
	
	public void hover_Teams() {
		Actions action = new Actions(driver);
		action.moveToElement(heading_teams).perform();
	}
	
	public void ClickIndia() {
			
		w.until(ExpectedConditions.elementToBeClickable(cat_India));
		cat_India.click();
	}
	
	public void openStatsforIndia() {
		w.until(ExpectedConditions.elementToBeClickable(link_stats)).click();
	}

}
