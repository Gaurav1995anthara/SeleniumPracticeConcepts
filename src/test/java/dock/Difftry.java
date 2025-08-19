package dock;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;

public class Difftry {

	@Test
	public static void setup() {
		
		//WebDriver driver = new ChromeDriver();
		
		RemoteWebDriver driver = new ChromeDriver();
		driver.get("");
		
		driver = new FirefoxDriver();
	}
}
