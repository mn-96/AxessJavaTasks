package WebDriver_Methods;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DatePicker_Task {
	
	public static void main (String[]args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.globalsqa.com/demo-site/datepicker/");
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement scrollTo = driver.findElement(By.xpath("(//div[normalize-space()='Pick a date by clicking on the text box.'])[1]"));
		js.executeScript("arguments[0].scrollIntoView()", scrollTo);
		
		WebElement frame = driver.findElement(By.xpath("(//iframe[@class='demo-frame'])[1]"));
		driver.switchTo().frame(frame);
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//input[@id='datepicker'])[1]")));
		driver.findElement(By.xpath("(//input[@id='datepicker'])[1]")).click();
		
		String date = "9";
		String month = "July";
		String year = "2026";
		
		while (true) {
			String calendarDate = driver.findElement(By.xpath("//div[@class='ui-datepicker-title']")).getText();
			if (calendarDate.equals(month+" "+year)) {
				break;
			}
			driver.findElement(By.xpath("//a[@title='Prev']")).click();
		}
		
		List<WebElement> dates = driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//td[@data-handler='selectDay']//a"));
		
		for (WebElement dateList: dates) {
			
			String chosenDate = dateList.getText();
			
			if(chosenDate.equals(date)) {
				dateList.click();
				break;
			}
		}
	}
}
