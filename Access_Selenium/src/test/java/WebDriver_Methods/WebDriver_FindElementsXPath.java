package WebDriver_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriver_FindElementsXPath {
	
	public static void main (String[]args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com");
		driver.findElement(By.xpath("//a[@class='ico-register']")).click();
		WebElement findElement = driver.findElement(By.xpath("//a[@class='ico-register']"));
		
		Point locate = findElement.getLocation();
		System.out.println(locate.getX());
		System.out.println(locate.getY());
		
		Dimension size = findElement.getSize();
		System.out.println(size);
		System.out.println(size.getHeight());
		System.out.println(size.getWidth());
		
		driver.findElement(By.xpath("//input[@id='gender-male' and @name='Gender']")).click();
		boolean selected = driver.findElement(By.xpath("//input[@id='gender-male' and @name='Gender']")).isSelected();
		System.out.println(selected);
		
		boolean enabled = driver.findElement(By.xpath("//input[contains(@id,'FirstName')]")).isEnabled();
		System.out.println(enabled);
		
		driver.findElement(By.xpath("//input[contains(@id,'FirstName')]")).sendKeys("CM Thalapathy");
		Class<? extends WebElement> class1 = driver.findElement(By.xpath("//input[contains(@id,'FirstName')]")).getClass();
		System.out.println(class1);
		
		driver.findElement(By.xpath("//input[starts-with(@name,'Last')]")).sendKeys("Vijay");
		String tagName = driver.findElement(By.xpath("//input[starts-with(@name,'Last')]")).getTagName();
		System.out.println(tagName);
		String attribute = driver.findElement(By.xpath("//input[starts-with(@name,'Last')]")).getAttribute(tagName);
		System.out.println(attribute);
		
		driver.findElement(By.xpath("//input[@id='Email' or @name='Email']")).sendKeys("cmvijay@tamilnadu.com");
		driver.findElement(By.xpath("//input[@id='Email' or @name='Email']")).clear();
		driver.findElement(By.xpath("//input[@id='Email' or @name='Email']")).sendKeys("cmvijayof@tamilnadu.com");
		
		driver.findElement(By.xpath("//input[@id='Password']")).sendKeys("04May@2026");
		driver.findElement(By.xpath("(//input[@type='password'])[2]")).sendKeys("04May@2026");
		
		boolean displayed = driver.findElement(By.xpath("//input[@id='register-button']")).isDisplayed();
		System.out.println(displayed);
		
		driver.findElement(By.xpath("//input[@id='register-button']")).click();
		Thread.sleep(1000);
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
		driver.findElement(By.xpath("//a[text()='Log out']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//a[@class='ico-login']")).click();
		
		driver.findElement(By.xpath("//input[@class='email']")).sendKeys("cmvijayof@tamilnadu.com");
		
		driver.findElement(By.xpath("//input[@id='Password']")).sendKeys("04May@2026");
		driver.findElement(By.xpath("//input[@id='RememberMe']")).click();
		driver.findElement(By.xpath("(//input[@type='submit'])[2]")).click();
		String loggedInMsg = driver.findElement(By.xpath("//h2[normalize-space()='Welcome to our store']")).getText();
		String expLogMsg ="Welcome to our store";
		if (loggedInMsg.equals(expLogMsg)) {
			System.out.println("Logged in successfully");
		}else {
		    System.out.println("Login failed");
		}
	}

}
