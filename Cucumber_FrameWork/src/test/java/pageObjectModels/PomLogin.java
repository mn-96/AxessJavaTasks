package pageObjectModels;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import driver.DriverMethod;

public class PomLogin  {
	
	WebDriver driver;
	
	public PomLogin(WebDriver driver){
		this.driver = driver;
	}
	
	
	By username = By.xpath("//input[@name='username']");
	By password = By.xpath("//input[@name='password']");
	By login = By.xpath("//button[@type='submit']");
	
	public void loginUsername(String Username) {
		driver.findElement(username).sendKeys(Username);
	}
	public void loginPassword(String Password) {
		driver.findElement(password).sendKeys(Password);
	}
	public void loginClick() throws InterruptedException {
		driver.findElement(login).click();
		Thread.sleep(2000);
	}
	public void loginValidation() throws InterruptedException {
		String result = driver.getTitle();
		Thread.sleep(2000);
		System.out.println(result);
		String expectedResult="OrangeHRM";

		if (result.equals(expectedResult)) {
		    System.out.println("Logged in successfully");
		} else {
		    System.out.println("Logged in failed");
		}
		Thread.sleep(1000);
		
	}
	

}
