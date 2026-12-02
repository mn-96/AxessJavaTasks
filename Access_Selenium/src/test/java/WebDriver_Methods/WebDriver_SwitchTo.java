package WebDriver_Methods;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriver_SwitchTo {
	
	public static void main (String[]args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,500)");
		
		driver.findElement(By.xpath("//button[@id='alertBtn']")).click();
		Thread.sleep(1000);
		
		Alert alert = driver.switchTo().alert();
		alert.accept();
		
		driver.findElement(By.xpath("//button[@id='confirmBtn']")).click();
		Thread.sleep(1000);
		alert.dismiss();
		
		driver.findElement(By.xpath("//button[@id='promptBtn']")).click();
		Thread.sleep(1000);
		alert.sendKeys(Keys.CONTROL + "a");
		Thread.sleep(2000);
		alert.sendKeys("Okay");
		alert.accept();
		
		driver.get("https://www.selenium.dev/selenium/web/alerts.html#");
		driver.findElement(By.xpath("//a[@id='prompt']")).click();
		alert.sendKeys("okay");
	}

}
