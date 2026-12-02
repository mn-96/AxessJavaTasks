package stepDefinition;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;

import driver.DriverMethod;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjectModels.PomAdmin;
import pageObjectModels.PomJobCreation;
import pageObjectModels.PomLogin;
import pageObjectModels.UserManagement;

public class EmployeeCreation extends DriverMethod {
	
	PomLogin login = new PomLogin(driver);
	PomAdmin admin = new PomAdmin(driver);
	PomJobCreation jobCreate = new PomJobCreation(driver);
	UserManagement userManage = new UserManagement(driver);
	
	@Given("the administrator user navigates to the application's login page")
	public void theAdministratorUserNavigatesToTheApplicationSLoginPage() throws InterruptedException {
		DriverMethod.uRL();
		Thread.sleep(2000);
	}
	@When("the administrator user enters the Username {string} and Password {string}, then selects the Sign In button")
	public void theAdministratorUserEntersTheUsernameAndPasswordThenSelectsTheSignInButton(String Username, String Password) throws InterruptedException {
		login.loginUsername(Username);
		login.loginPassword(Password);
		login.loginClick();
		Thread.sleep(1000);
	}
	@Then("the application should validate the correct credentials and grant the administrator user access")
	public void theApplicationShouldValidateTheCorrectCredentialsAndGrantTheAdministratorUserAccess() throws InterruptedException {
		login.loginValidation();
		Thread.sleep(1000);
	}
	@Then("the application dashboard should be displayed successfully for the user")
	public void theApplicationDashboardShouldBeDisplayedSuccessfullyForTheUser() throws AWTException, InterruptedException {
		Robot rb = new Robot();
		rb.keyPress(KeyEvent.VK_ENTER);
		rb.keyRelease(KeyEvent.VK_ENTER);
		Thread.sleep(1000);
	}
	@When("the administrator user navigates to the Administration section")
	public void theAdministratorUserNavigatesToTheAdministrationSection() throws InterruptedException {
		admin.adminClick();
		Thread.sleep(1000);
	}
	@When("opens the User Management page")
	public void opensTheUserManagementPage() throws InterruptedException {
	   userManage.userManagement();
	   Thread.sleep(1000);
	   userManage.user();
	   Thread.sleep(1000);
	   userManage.addUser();
	   Thread.sleep(2000);
	}
	@When("enters the required details for the new user EmployeeName {string} NewUsername {string} NewPassword: {string}")
	public void entersTheRequiredDetailsForTheNewUserEmployeeNameNewUsernameNewPassword(String EmployeeName, String NewUsername, String NewPassword) throws InterruptedException, AWTException {
	    userManage.userRole();
	    Thread.sleep(2000);
	    userManage.userRoleSelect();
	    Thread.sleep(1000);
	    userManage.employeeName(EmployeeName);
	    Thread.sleep(1000);
	    Actions actions = new Actions(driver);

	    actions.sendKeys(Keys.ARROW_DOWN).perform();
	    Thread.sleep(1000);

	    actions.sendKeys(Keys.ENTER).perform();
	    Thread.sleep(1000);
	    userManage.status();
	    Thread.sleep(2000);
	    userManage.selectStatus();
	    Thread.sleep(1000);
	    userManage.enterUsername(NewUsername);
	    Thread.sleep(1000);
	    userManage.enterPassword(NewPassword);
	    Thread.sleep(1000);
	    userManage.confirmPassword(NewPassword);
	    Thread.sleep(1000);
	}
	@When("clicks the Save option to submit the new user information")
	public void clicksTheSaveOptionToSubmitTheNewUserInformation() throws InterruptedException {
	    userManage.save();
	    Thread.sleep(3000);
	}
	@Then("the newly created employee details should be saved successfully in the application.")
	public void theNewlyCreatedEmployeeDetailsShouldBeSavedSuccessfullyInTheApplication() throws InterruptedException {
//	    userManage.getSuccessMsg();
//	    Thread.sleep(1000);
		userManage.empSuccessMsg();
		Thread.sleep(2000);
	}


}
