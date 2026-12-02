package WebDriver_Methods;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GitHub_Task {
	
	public static void main (String[]args) throws InterruptedException, IOException, AWTException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://github.com/login");
		driver.findElement(By.xpath("//input[@autocomplete='username']")).sendKeys("mn-96");
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("MN@Git96!");
		driver.findElement(By.xpath("//input[@value='Sign in']")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("(//button[@type='button'])[5]")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//a[@id='_r_5o_']")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("(//a[@data-turbo-frame='settings-frame']//span[normalize-space()='Developer settings'])[2]")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("(//button[@type='button'])[7]")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//a[@class='ActionListContent']//span[normalize-space()='Tokens (classic)']")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//summary[@role='button']//span[normalize-space()='Generate new token']")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//div[normalize-space()='Generate new token (classic)']")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//input[@autofocus='autofocus']")).sendKeys("To Generate new classic token");
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("(//input[@type='checkbox'])[1]")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("(//input[@type='checkbox'])[7]")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("(//input[@type='checkbox'])[8]")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("(//input[@type='checkbox'])[9]")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("(//input[@type='checkbox'])[10]")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("(//input[@type='checkbox'])[14]")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("(//input[@type='checkbox'])[17]")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("(//input[@type='checkbox'])[20]")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("(//input[@type='checkbox'])[21]")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("(//input[@type='checkbox'])[22]")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//clipboard-copy[@aria-label='Copy token']")).click();
		Thread.sleep(1000);
		

		ProcessBuilder pb = new ProcessBuilder("notepad.exe");
		pb.start();
		
		Thread.sleep(3000);
		
		Robot rb = new Robot();
		rb.keyPress(KeyEvent.VK_WINDOWS);
		rb.keyPress(KeyEvent.VK_UP);
		rb.keyRelease(KeyEvent.VK_UP);
		rb.keyRelease(KeyEvent.VK_WINDOWS);
		
		rb.delay(2000);
		
		rb.keyPress(KeyEvent.VK_CONTROL);
		rb.keyPress(KeyEvent.VK_V);
		rb.keyRelease(KeyEvent.VK_V);
		rb.keyRelease(KeyEvent.VK_CONTROL);
		
		rb.delay(2000);
		
		rb.keyPress(KeyEvent.VK_CONTROL);
		rb.keyPress(KeyEvent.VK_S);
		rb.keyRelease(KeyEvent.VK_S);
		rb.keyRelease(KeyEvent.VK_CONTROL);
		
		rb.delay(2000);
		
		String fileName = "githubtoken.txt";
		for(char c:fileName.toCharArray() ) {
			int keycode = KeyEvent.getExtendedKeyCodeForChar(c);
			rb.keyPress(keycode);
			rb.keyRelease(keycode);
		}
		
		rb.delay(2000);
		
		rb.keyPress(KeyEvent.VK_ENTER);
		rb.keyRelease(KeyEvent.VK_ENTER);
		
		rb.delay(2000);
		
		rb.keyPress(KeyEvent.VK_ALT);
		rb.keyPress(KeyEvent.VK_F4);
		rb.keyRelease(KeyEvent.VK_F4);
		rb.keyRelease(KeyEvent.VK_ALT);
		
	
	}

}
