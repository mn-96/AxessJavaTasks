package WebDriver_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriver_JSExecutors {

	public static void main(String[]args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.shelendrakumaracademy.com/");
	
	JavascriptExecutor js = (JavascriptExecutor) driver;
	WebElement webSite = driver.findElement(By.xpath("//a[@class='nav-lab-link']"));
	
	js.executeScript("arguments[0].click()", webSite);
	Thread.sleep(1000);
	
	js.executeScript("window.scrollBy(0, 850)"); // scroll down
	Thread.sleep(1000);
	
	js.executeScript("window.scrollBy(0, -350)"); // scroll up
	Thread.sleep(1000);
	
	js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
	Thread.sleep(1000);
	
	WebElement elt = driver.findElement(By.xpath("//span[text()='Dropdown']"));
	js.executeScript("arguments[0].scrollIntoView()", elt);
	Thread.sleep(1000);
	WebElement elt2 = driver.findElement(By.xpath("//span[text()='JavaScript Executor']"));
	js.executeScript("arguments[0].click()", elt2);
	Thread.sleep(1000);
	
	js.executeScript("window.scrollBy(0, -500)");
	
	WebElement value = driver.findElement(By.xpath("//input[@class='js-executor-input']"));
	js.executeScript("arguments[0].click()", value);
	js.executeScript("arguments[0].value='Hi Everyone';", value);
	
	String title = (String) js.executeScript("return document.title");
	System.out.println(title);
	
	String url = (String) js.executeScript("return window.location.href");
	System.out.println(url);
	
	}
}
