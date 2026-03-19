package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.BasePage;

public class LoginPage extends BasePage {
	
	
	
//	By userName = By.xpath("//input[@type='email']");
//	By password = By.xpath("//input[@type='password']");
//	By submit =  By.xpath("//button[@type='submit']");
	
	@FindBy(xpath = "//input[@type='emails']")
	WebElement userName;
	
	@FindBy(xpath ="//input[@type='password']")
	WebElement password;
	
	@FindBy(xpath ="//button[@type='submitt']")
	WebElement submit;
	
	public LoginPage(WebDriver driver){
		super(driver);
		PageFactory.initElements(driver, this);
	}
	
	public void login(String username, String pwd) {
		userName.click();
		userName.sendKeys(username);
		
		password.click();
		password.sendKeys(pwd);
		
		submit.click();
	}

}
