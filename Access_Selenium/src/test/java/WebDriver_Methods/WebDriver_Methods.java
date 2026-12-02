package WebDriver_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriver_Methods {
	
	public static void main (String[]args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.geeksforgeeks.org/");
		driver.manage().window().maximize();
		String url = driver.getCurrentUrl();
		String title = driver.getTitle();
		String pgsrc = driver.getPageSource();
		Thread.sleep(1000);
		System.out.println("The page URL is "+url);
		System.out.println("The page title is "+title);
		
		driver.navigate().back();
		Thread.sleep(1500);
		driver.navigate().forward();
		Thread.sleep(1000);
		driver.navigate().refresh();
		Thread.sleep(1000);
		driver.quit();
		
		driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		Thread.sleep(1000);
		String newUrl = driver.getCurrentUrl();
		System.out.println(newUrl);
	}
}
