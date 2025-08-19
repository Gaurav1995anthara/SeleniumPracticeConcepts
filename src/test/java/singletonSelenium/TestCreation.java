package singletonSelenium;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;



public class TestCreation {

	public WebDriver driver;
	
	
	@BeforeClass
	@Parameters("browser")
	public void setup(String browser) {
		
		driver = WebDriverManager.getInstance(browser).getDriver();
		driver.get("https://www.google.com");
		
	}
	
	@Test
	public void test1() {
		
		driver.getTitle();
	}
	
	@Test
	public void test2() {
		
		driver.getTitle();
	}
	
	@AfterClass
	public void teardown() {
		WebDriverManager.quitBrowser();
	}
}
