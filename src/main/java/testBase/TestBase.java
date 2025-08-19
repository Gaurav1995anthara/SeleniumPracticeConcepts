package testBase;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class TestBase {

	BrowserFactory bf = new BrowserFactory();
	
	@BeforeMethod
	public void LaunchApplication() {
		
		DriverFactory.getInstance().setDriver(bf.createBrowserInstance("chrome"));
		WebDriver driver = DriverFactory.getInstance().getDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://facebook.com");
		
	}
	
	@AfterMethod
	public void tearDown() throws InterruptedException {
		
		DriverFactory.getInstance().closeBrowser();
	}
}
