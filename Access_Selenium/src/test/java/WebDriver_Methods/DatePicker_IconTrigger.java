package WebDriver_Methods;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DatePicker_IconTrigger {
	
	public static void main(String[]args) {
	
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.globalsqa.com/demo-site/datepicker");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.xpath("//li[@id='Icon Trigger']")).click();
		
		WebElement frame = driver.findElement(By.xpath("(//iframe[@class='demo-frame'])[3]"));
		driver.switchTo().frame(frame);
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//img[@class='ui-datepicker-trigger']")));
		driver.findElement(By.xpath("//img[@class='ui-datepicker-trigger']")).click();
		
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
