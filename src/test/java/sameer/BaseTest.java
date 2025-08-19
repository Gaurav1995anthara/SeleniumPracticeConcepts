package sameer;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;

public class BaseTest {
	
	public ThreadLocal<WebDriver> driver1 = new ThreadLocal();
	
	public void setDriver(WebDriver driver) {
		System.out.println("a3");
		System.out.println(driver);
		this.driver1.set(driver);
		System.out.println(this.driver1);
		System.out.println("a4");
	}
	
	public WebDriver getDriver() {
		System.out.println("a5");
		System.out.println(this.driver1.get());
		return this.driver1.get();
		
	}
	
	@BeforeTest
	public void setupDriver() {
		String browser = "chrome";
		if(browser.equalsIgnoreCase("chrome")) {
			System.out.println("a1");
			setDriver(new ChromeDriver());
			System.out.println("a2");
		}
	}

}
