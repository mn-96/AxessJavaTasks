package WebDriver_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Iframes_Task {
	
	public static void main (String[]args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.hyrtutorials.com/p/frames-practice.html");
		Thread.sleep(1000);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,2400)");
		WebElement frame = driver.findElement(By.xpath("//iframe[@id='frm3']"));
		driver.switchTo().frame(frame);
		driver.switchTo().frame("frm1");
		String heading = driver.findElement(By.xpath("//h1[@class='post-title entry-title']")).getText();
		System.out.println(heading);
	//	driver.switchTo().defaultContent();
		driver.switchTo().parentFrame();
	//	driver.switchTo().frame(frame);
		js.executeScript("window.scrollBy(0,800)");
		driver.switchTo().frame("frm2");
		driver.findElement(By.xpath("//input[@id='firstName']")).sendKeys("MN");
		driver.findElement(By.xpath("//input[@id='lastName']")).sendKeys("SS");
		driver.findElement(By.xpath("//input[@id='englishchbx']")).click();
	}

}
