package stepDefinition;

import org.openqa.selenium.By;

import driver.DriverMethod;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class loginWithHooks extends DriverMethod {
	
	@Given("the user navigates to the application Login screen")
	public void theUserNavigatesToTheApplicationLoginScreen() throws InterruptedException {
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(1000);
	}
	@When("The user provides the Username {string}")
	public void theUserProvidesTheUsername(String Username) throws InterruptedException {
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys(Username);
		Thread.sleep(1000);
	}
	@When("The user provides the Password {string}")
	public void theUserProvidesThePassword(String Password) throws InterruptedException {
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys(Password);
		Thread.sleep(1000);
	}
	@When("The user selects the Login button")
	public void theUserSelectsTheLoginButton() throws InterruptedException {
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(1000);
	}
	@Then("The page should appear successfully")
	public void thePageShouldAppearSuccessfully() throws InterruptedException {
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
