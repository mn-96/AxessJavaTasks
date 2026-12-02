package WebDriver_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriver_Iframes {
	
	public static void main (String[]args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.hyrtutorials.com/p/frames-practice.html");
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,400)");
		WebElement frame = driver.findElement(By.xpath("//iframe[@id='frm2']"));
		driver.switchTo().frame(frame);
//		driver.switchTo().frame("frm2");
//		driver.switchTo().frame(2);
		driver.findElement(By.xpath("//input[@id='firstName']")).sendKeys("MN");
		driver.findElement(By.xpath("//input[@id='lastName']")).sendKeys("SS");
		driver.findElement(By.xpath("//input[@id='englishchbx']")).click();
	}

}
