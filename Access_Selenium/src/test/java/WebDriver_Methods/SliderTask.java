package WebDriver_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SliderTask {
	
	public static void main (String[]args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
//		driver.get("https://vinothqaacademy.com/");
//		Thread.sleep(6000);
//		driver.manage().window().maximize();
//		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		Actions actions = new Actions (driver);
//		
//		WebElement hover = driver.findElement(By.xpath("(//a[text()='Demo Sites'])[2]"));
//		
//		actions.moveToElement(hover);
//		Thread.sleep(1500);
//		
//		WebElement hover1 = driver.findElement(By.xpath("(//a[text()='Practice Automation'])[2]"));
//		actions.moveToElement(hover1);
//		Thread.sleep(1500);
//		
//		driver.findElement(By.xpath("(//a[text()='Mouse Event'])[2]")).click();
//		
		driver.get("https://vinothqaacademy.com/mouse-event/");
		Thread.sleep(6000);
		js.executeScript("window.scrollBy(0, 1500)");
		WebElement slidesection = driver.findElement(By.xpath("//h2[text()='Slider']"));
		js.executeScript("arguments[0].scrollIntoView", slidesection);
		
		WebElement sliderTrack = driver.findElement(By.xpath("//div[@class='slider-track']"));
		
		int sTW = sliderTrack.getSize().getWidth();
		System.out.println(sTW);
		
		WebElement slider = driver.findElement(By.xpath("//div[@id='handle_max']"));
		
		int sw = slider.getSize().getWidth();
		System.out.println(sw);
		 double min = Double.parseDouble(slider.getAttribute("aria-valuemin"));
		 double max = Double.parseDouble(slider.getAttribute("aria-valuemax"));
		 double value = Double.parseDouble(slider.getAttribute("aria-valuenow"));
		 
		 double s = sTW - sw;
		
		System.out.println(min);
		System.out.println(max);
		System.out.println(value);
		
		double valuePerPixel = (max-min)/s;
		System.out.println(valuePerPixel);
		
		Thread.sleep(2000);
		
		actions.clickAndHold(slider).moveByOffset(10, 0).release().perform();
		double value1 = Double.parseDouble(slider.getAttribute("aria-valuenow"));
		System.out.println(value1);
	}

}
