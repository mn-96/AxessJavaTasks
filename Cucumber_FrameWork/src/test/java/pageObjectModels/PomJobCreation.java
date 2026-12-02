package pageObjectModels;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class PomJobCreation {
	
	WebDriver driver;
	
	public PomJobCreation(WebDriver driver){
		this.driver = driver;
	}
	
	By jobMenu = By.xpath("//div[@class='oxd-topbar-body']//span[normalize-space()='Job']");
	By jobTitleOption = By.xpath("//div[@class='oxd-topbar-body']//a[normalize-space()='Job Titles']");
	By addJobTitle = By.xpath("//button[@class='oxd-button oxd-button--medium oxd-button--secondary']");
	By giveJobTitle = By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]");
	By giveJobDescription = By.xpath("//textarea[@placeholder='Type description here']");
	By uploadJobDetailsButton = By.xpath("//div[@class='oxd-file-button']");
	By submitButton = By.xpath("//button[@type='submit']");
	By successMsg = By.xpath("//div[@class='oxd-toast-content oxd-toast-content--success']//p[normalize-space()='Successfully Saved']");
	
	public void jobMenu() {
		driver.findElement(jobMenu).click();
	}
	public void jobTitleOption() {
		driver.findElement(jobTitleOption).click();
	}
	public void addJobTitle() {
		driver.findElement(addJobTitle).click();
	}
	public void giveJobTitle(String Title) {
		driver.findElement(giveJobTitle).sendKeys(Title);
	}
	public void giveJobDescription(String Description) {
		driver.findElement(giveJobDescription).sendKeys(Description);;
	}
	
	public void uploadJobDetailsButton() throws AWTException, InterruptedException {
			WebElement upload = driver.findElement(uploadJobDetailsButton);
		 
			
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
	
	public void submitButton() {
		driver.findElement(submitButton).click();
	}
	
	public void successMsg() throws InterruptedException {
		String SuccessMsg = driver.findElement(successMsg).getText();
		System.out.println(SuccessMsg);
		String expectedMsg="Successfully Saved";

		if (SuccessMsg.equals(expectedMsg)) {
		    System.out.println("Job Saved successfully");
		} else {
		    System.out.println("Job not Saved");
		}
		Thread.sleep(1000);
	}
}
