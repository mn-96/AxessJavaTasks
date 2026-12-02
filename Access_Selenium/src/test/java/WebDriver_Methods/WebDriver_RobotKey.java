package WebDriver_Methods;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import com.google.common.io.Files;

public class WebDriver_RobotKey {
	
	public static void main (String[]args) throws AWTException, IOException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://practice.expandtesting.com/upload");
		
		WebElement upload = driver.findElement(By.xpath("//input[@id='fileInput']"));
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView()", upload);
		
		Actions act = new Actions (driver);
		act.click(upload).perform();
		
		String filePath = "C:\\Users\\Smile\\OneDrive\\Pictures\\Screenshots\\Screenshot 2025-02-22 215454";
		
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
		
		driver.findElement(By.xpath("//button[@id='fileSubmit']")).click();
//		
//		// Take screenshot
//        TakesScreenshot ts = (TakesScreenshot) driver;
//
//        File src = ts.getScreenshotAs(OutputType.FILE);
//
//        // Save screenshot
//        File dest = new File(".\\ScreenShot_Storage\\uploadedRef.png");
//
//        FileUtils.copyFile(src, dest);
	}

}
