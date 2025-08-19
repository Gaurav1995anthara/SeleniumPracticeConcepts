package factoryPattern;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class LoginTestClass {

	WebDriver driver;
	
	@BeforeMethod
	public void setup() {
		
		driver = BrowserFactory.factory("chrome").createDriver();
		driver.get("");
	}
	
	
	@AfterMethod
	public void teardown() {
		
	}
}
