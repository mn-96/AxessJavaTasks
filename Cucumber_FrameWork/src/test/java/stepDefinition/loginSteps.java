package stepDefinition;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class loginSteps {
	
	WebDriver driver;
	
	@Given("The user is on the Login page")
	public void theUserIsOnTheLoginPage() throws InterruptedException {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(2000);
	}
	@When("The user enters a Username {string}")
	public void theUserEntersAUsername(String Username) throws InterruptedException {
		Thread.sleep(2000);
	    driver.findElement(By.xpath("//input[@name='username']")).sendKeys(Username);
	    Thread.sleep(1000);
	}
	@When("The user enters a Password {string}")
	public void theUserEntersAPassword(String Password) throws InterruptedException {
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys(Password);
		Thread.sleep(1000);
	}
	@When("The user clicks the Login button")
	public void theUserClicksTheLoginButton() throws InterruptedException {
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@type='submit']")).click();
	}
	@Then("I should see the logged in page")
	public void iShouldSeeTheLoggedInPage() throws InterruptedException {
		Thread.sleep(2000);
		String result = driver.getTitle();
		Thread.sleep(2000);
		System.out.println(result);
		String expectedResult="OrangeHRM";

		if (result.equals(expectedResult)) {
		    System.out.println("Logged in successfully");
		} else {
		    System.out.println("Logged in failed");
		}
		Thread.sleep(2000);
	}
	@Then("I should see validation message")
	public void iShouldSeeValidationMessage() throws InterruptedException {
		Thread.sleep(3000);
		String errorMsg = driver.findElement(By.xpath("//div[@class='oxd-alert-content oxd-alert-content--error']")).getText();
		Thread.sleep(3000);
		System.out.println(errorMsg);
		String expectedError="Invalid credentials";

		if (errorMsg.equals(expectedError)) {
		    System.out.println("Login failed");
		} else {
		    System.out.println("Login passed");
		}
	}

}
