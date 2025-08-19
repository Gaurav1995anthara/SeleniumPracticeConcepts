package parallelRun;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class ParTest1 {
	
	WebDriver driver;
	@BeforeSuite
	public void setupTest1() {
		
		System.out.println("setup");
		driver = new ChromeDriver();
		driver.get("https:\\www.google.com");
	}
	
	@Test
	public void add1() {
		
		driver.get("https:\\www.facebook.com");
		System.out.println("add1");
	}
	
	
	@Test
	public void sub1() {
		driver.get("https:\\www.facebook.com");
		System.out.println("sub1");
	}
	
	@AfterSuite
	public void teatDown1() {
		System.out.println("close");
		driver.close();
	}

}
