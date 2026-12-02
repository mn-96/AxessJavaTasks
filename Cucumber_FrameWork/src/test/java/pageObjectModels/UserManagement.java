package pageObjectModels;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class UserManagement extends PomLogin {
	
	public UserManagement(WebDriver driver){
		super(driver);
		
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//div[@class='oxd-topbar-body']//span[normalize-space()='User Management']")
	WebElement userManagement;
	
	@FindBy(xpath = "//div[@class='oxd-topbar-body']//a[normalize-space()='Users']")
	WebElement user;
	
	@FindBy(xpath = "//button[normalize-space()='Add']")
	WebElement addUser;
	
	@FindBy(xpath = "(//div[@class='oxd-select-wrapper']//div[@class='oxd-select-text-input'])[1]")
	WebElement userRole;
	
	@FindBy(xpath = "//div[@class='oxd-select-wrapper']//div[normalize-space()='Admin']")
	WebElement userRoleSelect;
	
	@FindBy(xpath = "//input[@placeholder='Type for hints...']")
	WebElement employeeName;
	
	@FindBy(xpath = "(//div[@class='oxd-select-wrapper']//div[@class='oxd-select-text-input'])[2]")
	WebElement status;
	
	@FindBy(xpath = "//div[@class='oxd-select-wrapper']//div[normalize-space()='Enabled']")
	WebElement selectStatus;
	
	@FindBy(xpath = "(//input[@class='oxd-input oxd-input--active'])[2]")
	WebElement enterUsername;
	
	@FindBy(xpath = "(//div//input[@type='password'])[1]")
	WebElement enterPassword;
	
	@FindBy(xpath = "(//div//input[@type='password'])[2]")
	WebElement confirmPassword;
	
	@FindBy(xpath = "//button[@type='submit']")
	WebElement save;
	
	@FindBy(xpath = "//div[@class='oxd-toast-content oxd-toast-content--success']//p[normalize-space()='Successfully Saved']")
	WebElement empSuccessmsg;
	
	public void userManagement() {
		userManagement.click();
	}
	
	public void user() {
		user.click();
	}
	
	public void addUser() {
		addUser.click();
	}
	
	public void userRole() {
		userRole.click();
	}
	
	public void userRoleSelect() {
		userRoleSelect.click();
	}
	
	public void employeeName(String EmployeeName) throws InterruptedException, AWTException {
		employeeName.sendKeys(EmployeeName);
		Thread.sleep(1000);
//		Robot rb = new Robot();
//		rb.keyPress(KeyEvent.VK_DOWN);
//		rb.keyRelease(KeyEvent.VK_DOWN);
//		Thread.sleep(1000);
//		rb.keyPress(KeyEvent.VK_ENTER);
//		rb.keyRelease(KeyEvent.VK_ENTER);
//		Thread.sleep(1000);
//		Actions actions = new Actions(driver);
//
//		actions.sendKeys(Keys.ARROW_DOWN).perform();
//		Thread.sleep(1000);
//
//		actions.sendKeys(Keys.ENTER).perform();
//		Thread.sleep(1000);
	}
	
	public void enterUsername(String NewUsername) {
		enterUsername.sendKeys(NewUsername);
	}
	
	public void enterPassword(String NewPassword) {
		enterPassword.sendKeys(NewPassword);
	}
	
	public void confirmPassword(String NewPassword) {
		confirmPassword.sendKeys(NewPassword);
	}
	
	public void status() {
		status.click();
	}
	
	public void selectStatus() {
		selectStatus.click();
	}
	
	public void save() {
		save.click();
	}
	
	public String getSuccessMsg() {
		return empSuccessmsg.getText();
	}
	
	public String empSuccessMsg() throws InterruptedException {
		String empSuccessMsg = getSuccessMsg();
		System.out.println(empSuccessMsg);
		String expectedMsg="Successfully Saved";

		if (empSuccessMsg.equals(expectedMsg)) {
		    System.out.println("Employee created successfully");
		} else {
		    System.out.println("Employee Saved");
		}
		Thread.sleep(1000);
		return expectedMsg;
	}
}
