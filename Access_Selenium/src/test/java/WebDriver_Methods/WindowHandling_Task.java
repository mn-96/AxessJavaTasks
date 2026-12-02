package WebDriver_Methods;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowHandling_Task {
public static void main (String[]args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://vinothqaacademy.com/multiple-windows/");
		Thread.sleep(5000);
		String parenttitle = driver.getTitle();
		System.out.println(parenttitle);
		String parentwindow = driver.getWindowHandle();
		System.out.println(parentwindow);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0, 150)");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[@name='newbrowserwindow123']")).click();
 		driver.findElement(By.xpath("//button[@name='145newbrowsertab234']")).click();
 		driver.findElement(By.xpath("//button[@name='123newmessagewindow321']")).click();
		Set<String>windowhandles = driver.getWindowHandles();
		for(String handle: windowhandles) {
			driver.switchTo().window(handle);
			String title = driver.getTitle();
			System.out.println(handle);
			System.out.println(title);
		}
	}
}
