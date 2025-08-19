package parallelRun;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ParTest2 {

	WebDriver driver = new ChromeDriver();
	@Test
	public void add2() {
		
		driver.get("https:\\www.facebook.com");
		System.out.println("add2");
	}
	
	
	@Test
	public void sub2() {
		
		driver.get("https:\\www.facebook.com");
		System.out.println("sub2");
	}
}
