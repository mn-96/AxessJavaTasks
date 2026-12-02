package WebDriver_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriver_AxisMethods {

	public static void main (String[]args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com");
		
		driver.findElement(By.xpath("//div[@class='header-links-wrapper']//a[@class='ico-register']")).click();
		driver.findElement(By.xpath("//div[@class='page registration-page']//input[@id='gender-male']")).click();
		driver.findElement(By.xpath("//div[@class='inputs']/following::input[@id='FirstName']")).sendKeys("mn");
		driver.findElement(By.xpath("//div[@class='inputs']/preceding::input[@id='LastName']")).sendKeys("ss");
		driver.findElement(By.xpath("//div[@class='inputs']/following::input[@id='Email']")).sendKeys("mnss@mail.com");
		driver.findElement(By.xpath("//div[@class='title']/following-sibling::div[@class='form-fields']//input[@id='Password']")).sendKeys("manchSS");
		driver.findElement(By.xpath("//div[@class='title']/following-sibling::div[@class='form-fields']//input[@id='ConfirmPassword']")).sendKeys("manchSS");
		driver.findElement(By.xpath("//div[@class='page registration-page']//descendant::input[@type='submit']")).click();
	}
	
}
