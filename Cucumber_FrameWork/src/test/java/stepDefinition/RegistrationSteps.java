package stepDefinition;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class RegistrationSteps {
	
	WebDriver driver;
	
	@Given("The user is on the Register page1")
	public void theUserIsOnTheRegisterPage1() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.xpath("//a[@class='ico-register']")).click();
	 	}
	@When("The user enter a valid Firstname {string} and Lastname {string}")
	public void theUserEnterAValidFirstnameAndLastname(String Firstname, String Lastname) {
		driver.findElement(By.xpath("//input[@id='gender-male']")).click();
		driver.findElement(By.xpath("//input[@id='FirstName']")).sendKeys(Firstname);
		driver.findElement(By.xpath("//input[@id='LastName']")).sendKeys(Lastname);
	    
	}
	@When("The user enter a valid email {string}")
	public void theUserEnterAValidEmail(String email) {
		driver.findElement(By.xpath("//input[@id='Email']")).sendKeys(email);
	 
	}
	@When("The user enter a valid password {string} and ConfirmPassword {string}")
	public void theUserEnterAValidPasswordAndConfirmPassword(String password, String ConfirmPassword) {
		driver.findElement(By.xpath("//input[@id='Password']")).sendKeys(password);
		driver.findElement(By.xpath("//input[@id='ConfirmPassword']")).sendKeys(ConfirmPassword);
	}
	@When("The user clicks the Register submit button")
	public void theUserClicksTheRegisterSubmitButton() throws InterruptedException {
		driver.findElement(By.xpath("//input[@id='register-button']")).click();
		Thread.sleep(3000);
	}
	@Then("I should see the registration completed message")
	public void iShouldSeeTheRegistrationCompletedMessage() throws InterruptedException {
		Thread.sleep(2000);
		String result = driver.findElement(By.className("result")).getText();
		Thread.sleep(2000);
		System.out.println(result);
		String expectedResult="Your registration completed";

		if (result.equals(expectedResult)) {
		    System.out.println("Registration completed successfully");
		} else {
		    System.out.println("Registration failed");
		}
		Thread.sleep(2000);
//		 Registration Success o`r Failure Validation

//        if (driver.findElements(By.className("result")).size() > 0) {
//
//            // Registration Success
//
//            String title = driver.getTitle();
//            System.out.println("Page Title: " + title);
//
//            String result = driver.findElement(By.className("result")).getText();
//            System.out.println("Actual Result: " + result);
//
//            String expectedResult = "Your registration completed";
//
//            if (result.equals(expectedResult)) {
//
//                System.out.println("Registration completed successfully");
//
//            } else {
//
//                System.out.println("Registration failed");
//
//            }
//
//        } else {
//
//            // Registration Failure
//
//            String errorMsg = driver.findElement(
//                By.xpath("//div[@class='validation-summary-errors']")
//            ).getText();
//
//            System.out.println("Error Message: " + errorMsg);
//
//            String expectedError = "The specified email already exists";
//
//            if (errorMsg.contains(expectedError)) {
//
//                System.out.println("Registration Failed");
//
//            } else {
//
//                System.out.println("Registration passed");
//
//            }
//        }
	}
	@Then("The registration fails")
	public void theRegistrationFails() throws InterruptedException {
		Thread.sleep(3000);
		String errorMsg = driver.findElement(By.xpath("//div[@class='validation-summary-errors']")).getText();
		Thread.sleep(3000);
		System.out.println(errorMsg);
		String expectedError="The specified email already exists";

		if (errorMsg.equals(expectedError)) {
		    System.out.println("Registration Failed");
		} else {
		    System.out.println("Registration passed");
		}
	}

}
