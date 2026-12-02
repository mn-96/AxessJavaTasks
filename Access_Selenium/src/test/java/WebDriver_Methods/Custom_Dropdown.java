package WebDriver_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Custom_Dropdown {
	
	public static void main (String[]args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//button[@id='radix-:r2:']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//a[@role='menuitem'])[3]")).click();
	}

}
