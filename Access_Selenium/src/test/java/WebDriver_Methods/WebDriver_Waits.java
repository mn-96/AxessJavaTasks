package WebDriver_Methods;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriver_Waits {
	
	public static void main (String[]args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.hyrtutorials.com/p/waits-demo.html");
		driver.manage().window().maximize();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement elt = driver.findElement(By.xpath("//h1[@itemprop='name']"));
		js.executeScript("arguments[0].scrollIntoView()", elt);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.findElement(By.xpath("//button[@id='btn1']")).click();
		driver.findElement(By.xpath("(//input[@id='txt1'])[1]")).sendKeys("CM");
		
		driver.findElement(By.xpath("//button[@id='btn2']")).click();
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//input[@id='txt2'])[1]")));
		
		driver.findElement(By.xpath("(//input[@id='txt2'])[1]")).sendKeys("CM");
	}

}
