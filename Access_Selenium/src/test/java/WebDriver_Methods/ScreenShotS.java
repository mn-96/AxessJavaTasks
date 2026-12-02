package WebDriver_Methods;

import java.awt.AWTException;
import java.awt.Rectangle;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScreenShotS {
	
	public static void main (String[]args) throws IOException, AWTException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.hyrtutorials.com/p/waits-demo.html");
			
	    TakesScreenshot ts = (TakesScreenshot) driver;
	
	    File src = ts.getScreenshotAs(OutputType.FILE);
	
	    File dest = new File(".\\ScreenShot_Storage\\homePage.png");
	
	    FileUtils.copyFile(src, dest);
	    
	    WebElement section = driver.findElement(By.xpath("//div[@class='post-outer']"));
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView()", section);
		
		File eltsrc = section.getScreenshotAs(OutputType.FILE);
		File eltdest = new File(".\\ScreenShot_Storage\\section.png");
		FileUtils.copyFile(eltsrc, eltdest);
		
		Robot rb = new Robot();
		Rectangle rect = new Rectangle(Toolkit.getDefaultToolkit().getScreenSize());
		BufferedImage capture = rb.createScreenCapture(rect);
		ImageIO.write(capture, "png", new File(".\\ScreenShot_Storage\\rect.png"));
		
		
	}

}
