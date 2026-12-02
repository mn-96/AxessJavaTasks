package stepDefinition;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import driver.DriverMethod;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjectModels.PomAdmin;
import pageObjectModels.PomJobCreation;
import pageObjectModels.PomLogin;

public class JobTitleUsing_POM_Task extends DriverMethod{
	
	PomLogin login = new PomLogin(driver);
	PomAdmin admin = new PomAdmin(driver);
	PomJobCreation jobCreate = new PomJobCreation(driver);
	
	@Given("the administrator opens the application's sign-in screen")
	public void theAdministratorOpensTheApplicationSSignInScreen() throws InterruptedException {
	    DriverMethod.uRL();
	    Thread.sleep(2000);
	}
	@When("the administrator provides the Username {string} and Password {string} and clicks on the Sign In option")
	public void theAdministratorProvidesTheUsernameAndPasswordAndClicksOnTheSignInOption(String Username, String Password) throws InterruptedException {
	   login.loginUsername(Username);
	   login.loginPassword(Password);
	   login.loginClick();
	   Thread.sleep(1000);
	}
	@Then("the system should authenticate the administrator successfully")
	public void theSystemShouldAuthenticateTheAdministratorSuccessfully() throws InterruptedException {
		login.loginValidation();
		Thread.sleep(1000);
	}
	@Then("the home dashboard should be visible")
	public void theHomeDashboardShouldBeVisible() throws AWTException, InterruptedException {
		Robot rb = new Robot();
		rb.keyPress(KeyEvent.VK_ENTER);
		rb.keyRelease(KeyEvent.VK_ENTER);
		Thread.sleep(1000);
	}
	@When("the administrator accesses the Administration menu")
	public void theAdministratorAccessesTheAdministrationMenu() throws InterruptedException {
	   admin.adminClick();
	   Thread.sleep(1000);
	}
	@When("opens the Job Titles management page")
	public void opensTheJobTitlesManagementPage() throws InterruptedException {
	    jobCreate.jobMenu();
	    Thread.sleep(1000);
	    jobCreate.jobTitleOption();
	    Thread.sleep(2000);
	    jobCreate.addJobTitle();
	    Thread.sleep(1000);
	}
	@When("fills in the required information for a new job Title {string} and Description {string}")
	public void fillsInTheRequiredInformationForANewJobTitleAndDescription(String Title, String Description) throws InterruptedException, AWTException {
	    jobCreate.giveJobTitle(Title);
	    Thread.sleep(1000);
	    jobCreate.giveJobDescription(Description);
	    Thread.sleep(1500);
	    jobCreate.uploadJobDetailsButton();
	    Thread.sleep(2000);
	}
	@When("submits the entered details using the Save option")
	public void submitsTheEnteredDetailsUsingTheSaveOption() throws AWTException, InterruptedException {
		jobCreate.submitButton();
	    Thread.sleep(2000);
	}
	@Then("the newly added job title should be saved successfully")
	public void theNewlyAddedJobTitleShouldBeSavedSuccessfully() throws InterruptedException {
	    jobCreate.successMsg();
	    Thread.sleep(2000);
	}

	
}
