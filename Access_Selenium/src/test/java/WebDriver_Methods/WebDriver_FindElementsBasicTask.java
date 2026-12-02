package WebDriver_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriver_FindElementsBasicTask {
	
	public static void main (String[]args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.linkText("Register")).click();
		driver.findElement(By.cssSelector("#gender-male")).click();
		driver.findElement(By.id("FirstName")).sendKeys("MS");
		driver.findElement(By.name("LastName")).sendKeys("Dhoni");
		driver.findElement(By.cssSelector("input[data-val-email='Wrong email']")).sendKeys("msd070707@cricket.com");
		driver.findElement(By.cssSelector("input[data-val-required^='Password']")).sendKeys("ms0707");
		driver.findElement(By.cssSelector("input[id*='ConfirmPassword']")).sendKeys("ms0707");
		driver.findElement(By.cssSelector("input[value='Register'][name='register-button']")).click();
		String title = driver.getTitle();
		System.out.println(title);
		String result = driver.findElement(By.className("result")).getText();
		System.out.println(result);
		String expectedResult="Your registration completed";

		if (result.equals(expectedResult)) {
		    System.out.println("Registration completed successfully");
		} else {
		    System.out.println("Registration failed");
		}
	}

}
