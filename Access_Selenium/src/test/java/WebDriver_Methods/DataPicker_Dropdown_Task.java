package WebDriver_Methods;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DataPicker_Dropdown_Task {
	
	public static void main(String[]args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.globalsqa.com/demo-site/datepicker");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
//		JavascriptExecutor js = (JavascriptExecutor) driver;
//		WebElement scrollTo = driver.findElement(By.xpath("//li[@id='DropDown DatePicker']"));
//		js.executeScript("arguments[0].scrollIntoView()", scrollTo);
//		
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[@id='DropDown DatePicker']")));
		
		driver.findElement(By.xpath("//li[@id='DropDown DatePicker']")).click();
		
		WebElement frame = driver.findElement(By.xpath("(//iframe[@class='demo-frame'])[2]"));
		driver.switchTo().frame(frame);
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//input[@id='datepicker'])[1]")));
		driver.findElement(By.xpath("(//input[@id='datepicker'])[1]")).click();
		
		String date = "9";
		String month = "Jul";
		String year = "2019";
		
		WebElement monthDrp = driver.findElement(By.xpath("//select[@class='ui-datepicker-month']"));
		
		Select slt = new Select (monthDrp);
		slt.selectByVisibleText(month);
		
		WebElement yearDrp = driver.findElement(By.xpath("//select[@class='ui-datepicker-year']"));
		
		Select slt1 = new Select (yearDrp);
		slt1.selectByVisibleText(year);
		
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
