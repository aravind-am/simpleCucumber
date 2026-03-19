package base;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseDriver {
	//private static WebDriver driver;
	
	private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
	
	private BaseDriver() {
		
	}
	
	public static void launchDriver() {
		WebDriver Ldriver = null;
		if(driver.get() == null) {
		WebDriverManager.chromedriver().setup();
		Ldriver = new ChromeDriver();
		driver.set(Ldriver);
		Ldriver.manage().window().maximize();
		}
		
	}
	public static WebDriver getDriver() {
		return driver.get();
	}
	
	public static void driverQuit() {
		if(driver.get() != null) {
			driver.get().quit();
			driver.remove();
		}
	}

}
