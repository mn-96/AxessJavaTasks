package pageObjectModels;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PomAdmin {
	
	WebDriver driver;
	
	public PomAdmin(WebDriver driver){
		this.driver = driver;
	}

	By adminMenu = By.xpath("//a[normalize-space()='Admin']");
	
	public void adminClick() {
		driver.findElement(adminMenu).click();
	}
}
