package WebDriver_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class findElementsBasicTask {
	
public static void main (String[]args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.linkText("Register")).click();
		driver.findElement(By.cssSelector("#gender-male")).click();
		driver.findElement(By.id("FirstName")).sendKeys("MS");
		driver.findElement(By.name("LastName")).sendKeys("Dhoni");
		driver.findElement(By.cssSelector("input[data-val-email='Wrong email']")).sendKeys("msd070707@cricket.com");
		driver.findElement(By.cssSelector("input[data-val-required^='Password']")).sendKeys("ms0707");
		driver.findElement(By.cssSelector("input[id*='ConfirmPassword']")).sendKeys("ms0707");
		driver.findElement(By.cssSelector("input[value='Register'][name='register-button']")).click();
		Thread.sleep(3000);

        // Registration Success or Failure Validation

        if (driver.findElements(By.className("result")).size() > 0) {

            // Registration Success

            String title = driver.getTitle();
            System.out.println("Page Title: " + title);

            String result = driver.findElement(By.className("result")).getText();
            System.out.println("Actual Result: " + result);

            String expectedResult = "Your registration completed";

            if (result.equals(expectedResult)) {

                System.out.println("Registration completed successfully");

            } else {

                System.out.println("Registration failed");

            }

        } else {

            // Registration Failure

            String errorMsg = driver.findElement(
                By.xpath("//div[@class='validation-summary-errors']")
            ).getText();

            System.out.println("Error Message: " + errorMsg);

            String expectedError = "The specified email already exists";

            if (errorMsg.contains(expectedError)) {

                System.out.println("Registration Failed");

            } else {

                System.out.println("Registration passed");

            }
        }
}
}
