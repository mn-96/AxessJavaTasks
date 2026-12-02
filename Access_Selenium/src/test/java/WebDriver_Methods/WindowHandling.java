package WebDriver_Methods;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowHandling {
	
	public static void main (String[]args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://vinothqaacademy.com/multiple-windows/");
		Thread.sleep(5000);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0, 150)");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[@name='newbrowserwindow123']")).click();
 		driver.findElement(By.xpath("//button[@name='145newbrowsertab234']")).click();
 		driver.findElement(By.xpath("//button[@name='123newmessagewindow321']")).click();
		Set<String>windowhandles = driver.getWindowHandles();
		List<String> window= new ArrayList<String>(windowhandles);
		String w1 = window.get(0);
		String w2 = window.get(1);
		String w3 = window.get(2);
		String w4 = window.get(3);
		driver.switchTo().window(w2);
		driver.manage().window().maximize();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@id='nameInput']")).sendKeys("Thalapathy Vijay");
		driver.findElement(By.xpath("//input[@id='roleInput']")).sendKeys("Cheif Minister");
		driver.findElement(By.xpath("//input[@id='emailInput']")).sendKeys("cm@tn.in");
		driver.findElement(By.xpath("//input[@id='locationInput']")).sendKeys("Tamilnadu");
		driver.findElement(By.xpath("//input[@id='departmentInput']")).sendKeys("Government");
		driver.findElement(By.xpath("//button[@id='addBtn']")).click();
		driver.manage().window().minimize();
		driver.switchTo().window(w3);
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@id='nameInput']")).sendKeys("Thalapathy Vijay");
		driver.findElement(By.xpath("//input[@id='roleInput']")).sendKeys("Cheif Minister");
		driver.findElement(By.xpath("//input[@id='emailInput']")).sendKeys("cm@tn.in");
		driver.findElement(By.xpath("//input[@id='locationInput']")).sendKeys("Tamilnadu");
		driver.findElement(By.xpath("//input[@id='departmentInput']")).sendKeys("Government");
		driver.findElement(By.xpath("//button[@id='addBtn']")).click();
		driver.switchTo().window(w1);
	}

}
