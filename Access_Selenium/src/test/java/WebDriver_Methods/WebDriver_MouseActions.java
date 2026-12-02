package WebDriver_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class WebDriver_MouseActions {
	
	public static void main (String[]args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/");
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0, 500)");
		
		Actions actions = new Actions (driver);
		 WebElement mouseHover = driver.findElement(By.xpath("//button[@class='dropbtn']"));
		 actions.moveToElement(mouseHover).perform();
		 
		 WebElement doubleClk = driver.findElement(By.xpath("//button[text()='Copy Text']"));
		 actions.doubleClick(doubleClk).perform();
		 
		 WebElement drag = driver.findElement(By.xpath("//div[@id='draggable']"));
		 WebElement drop = driver.findElement(By.xpath("//div[@id='droppable']"));
		 
		 actions.dragAndDrop(drag, drop).perform();
		 
		 WebElement slider1 = driver.findElement(By.xpath("(//span[@tabindex='0'])[1]"));
		 WebElement slider2 = driver.findElement(By.xpath("(//span[@tabindex='0'])[2]"));
		 actions.clickAndHold(slider1).moveByOffset(-20, 0).release().perform();
		 actions.clickAndHold(slider2).moveByOffset(20, 0).release().perform();
		 
		 actions.contextClick(slider2).perform();
	}

}
