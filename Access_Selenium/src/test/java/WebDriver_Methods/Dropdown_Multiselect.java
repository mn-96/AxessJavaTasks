package WebDriver_Methods;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdown_Multiselect {
	
	public static void main (String[]args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement elt = driver.findElement(By.xpath("//label[@for='colors']"));
		js.executeScript("arguments[0].scrollIntoView()", elt);
		WebElement drpdn = driver.findElement(By.xpath("//select[@id='colors']"));
		
		Select slt = new Select (drpdn);
		List<WebElement>droplist = slt.getOptions();
		for (WebElement options: droplist) {
			System.out.println(options.getText());
		}
		slt.selectByIndex(0);
		Thread.sleep(1000);
		slt.selectByIndex(1);
		slt.selectByValue("yellow");
		Thread.sleep(1000);
		WebElement opt = driver.findElement(By.xpath("(//option[@value='green'])[2]"));
		js.executeScript("arguments[0].scrollIntoView({block:'nearest'});",opt);
		Thread.sleep(2000);
		slt.selectByVisibleText("White");
		Thread.sleep(2000);
		WebElement red = driver.findElement(By.xpath("(//option[@value='red'])[2]"));
		js.executeScript("arguments[0].scrollIntoView({block:'nearest'});",red);
		Thread.sleep(1000);
		slt.deselectByIndex(0);
		List<WebElement> sltd = slt.getAllSelectedOptions();
		System.out.println("Here selected options are");
		for (WebElement opts: sltd) {
			System.out.println(opts.getText());
		}
	}

}
