package stepDefinition;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import driver.DriverMethod;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class JobTitleCreation_Task extends DriverMethod {
	
	@Given("the user goes to the application Login page")
	public void theUserGoesToTheApplicationLoginPage() throws InterruptedException {
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(1000);
	}
	@When("The user gives the Username {string} and the Password {string}")
	public void theUserGivesTheUsernameAndThePassword(String Username, String Password) throws InterruptedException {
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys(Username);
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys(Password);
		Thread.sleep(1000);
	}
	@Then("The user is clicking the Login button")
	public void theUserIsClickingTheLoginButton() throws InterruptedException {
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(1000);
	}
	
	@Then("the user should be successfully logged in")
	public void theUserShouldBeSuccessfullyLoggedIn() throws InterruptedException {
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
	@Then("the application dashboard should be displayed")
	public void theApplicationDashboardShouldBeDisplayed() throws AWTException, InterruptedException {
		Robot rb = new Robot();
		rb.keyPress(KeyEvent.VK_ENTER);
		rb.keyRelease(KeyEvent.VK_ENTER);
		Thread.sleep(1000);
	}
	@Then("the user navigates to the Admin tab and the user selects the Job Titles section")
	public void theUserNavigatesToTheAdminTabAndTheUserSelectsTheJobTitlesSection() throws InterruptedException {
	    driver.findElement(By.xpath("//a[normalize-space()='Admin']")).click();
	    Thread.sleep(1000);
	    driver.findElement(By.xpath("//div[@class='oxd-topbar-body']//span[normalize-space()='Job']")).click();
	    Thread.sleep(1000);
	    driver.findElement(By.xpath("//div[@class='oxd-topbar-body']//a[normalize-space()='Job Titles']")).click();
	    Thread.sleep(1000);
	}
	@Then("User enters the Job details")
	public void userEntersTheJobDetails() throws InterruptedException, AWTException {
		driver.findElement(By.xpath("//button[@class='oxd-button oxd-button--medium oxd-button--secondary']")).click();
	    Thread.sleep(1000);
	    driver.findElement(By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]")).sendKeys("Asst. Engg");
	    Thread.sleep(1000);
	    driver.findElement(By.xpath("//textarea[@placeholder='Type description here']")).sendKeys("Asst. Engg in Mech");
	    Thread.sleep(1000);
	    
	    WebElement upload = driver.findElement(By.xpath("//div[@class='oxd-file-button']"));
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView()", upload);
		
		Actions act = new Actions (driver);
		act.click(upload).perform();
		
		String filePath = "C:\\Users\\Smile\\Downloads\\c4611_sample_explain";
		
		StringSelection select = new StringSelection(filePath);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(select, null);
		
		Robot rb = new Robot();
		rb.delay(1000);
		
		rb.keyPress(KeyEvent.VK_CONTROL);
		rb.keyPress(KeyEvent.VK_V);
		rb.keyRelease(KeyEvent.VK_V);
		rb.keyRelease(KeyEvent.VK_CONTROL);
		
		rb.delay(1000);
		rb.keyPress(KeyEvent.VK_ENTER);
		rb.keyRelease(KeyEvent.VK_ENTER);
		
		Thread.sleep(1000);
	}
	@Then("the user clicks the Save button")
	public void theUserClicksTheSaveButton() throws InterruptedException {
		driver.findElement(By.xpath("//button[@type='submit']")).click();
	    Thread.sleep(1000);
	}

}
