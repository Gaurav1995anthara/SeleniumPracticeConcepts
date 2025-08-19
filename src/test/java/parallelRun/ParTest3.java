package parallelRun;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ParTest3 {
	WebDriver driver = new ChromeDriver();
	

	@Test
	public void add3() {
		driver.get("https:\\www.facebook.com");
		System.out.println("add3");
	}
	
	
	@Test
	public void sub3() {
		driver.get("https:\\www.facebook.com");
		System.out.println("sub3");
	}
}
