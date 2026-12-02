package WebDriver_Methods;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class WebDriver_SelectDropdown {
	
	public static void main (String[]args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://practice.expandtesting.com/dropdown");
		driver.manage().window().maximize();
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement elt = driver.findElement(By.xpath("//h2[text()='Simple dropdown']"));
		js.executeScript("arguments[0].scrollIntoView()", elt);
		
		WebElement drpdn = driver.findElement(By.xpath("//select[@id='dropdown']"));
		
		Select slt = new Select (drpdn);
		List<WebElement> drplist = slt.getOptions();
		for (WebElement options: drplist) {
			System.out.println(options.getText());
		}
		slt.selectByIndex(1);
		Thread.sleep(2000);
		slt.selectByValue("2");
		Thread.sleep(2000);
		slt.selectByVisibleText("Option 1");
		
		for(int i=1; i<=drplist.size()-1;i++) {
			slt.selectByIndex(i);
			System.out.println("Selected dropdown "+i+" is "+slt.getFirstSelectedOption().getText());
		}
	}

}
