package driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DriverMethod {
	
	public static WebDriver driver;
	
	public static void initializeDriver() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
	}

	public static WebDriver getDriver() {
		return driver;
	}
	
	public static WebDriver quitDriver() {
		if(driver!=null) {
			driver.quit();
		}
		return driver;
	}
	
	public static void uRL() {
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}

}
