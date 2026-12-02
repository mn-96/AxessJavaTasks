package WebDriver_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Svg_Element {
	
	public static void main (String[]args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/");
		
		WebElement elt = driver.findElement(By.xpath("//h2[normalize-space()='SVG Elements']"));
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView()", elt);
		
		String svg = driver.findElement(By.xpath("//*[local-name()='circle' and @fill='red']")).getAttribute("fill");
		System.out.println(svg);
		
		String svgr = driver.findElement(By.xpath("//*[local-name()='svg']//*[local-name()='rect' and @fill='green']")).getAttribute("fill");
		System.out.println(svgr);
	}

}
