package hooks;

import org.openqa.selenium.WebDriver;

import driver.DriverMethod;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hook1 extends DriverMethod{
	
	@Before
	public void before (Scenario scenario) throws InterruptedException {
		DriverMethod.initializeDriver();
	}
	
	@After
	public void after (Scenario scenario) {
		DriverMethod.quitDriver();	
	}

}
