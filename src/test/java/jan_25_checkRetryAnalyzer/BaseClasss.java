package jan_25_checkRetryAnalyzer;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseClasss {
	public static WebDriver driver;

	public static void setup() {

		driver = new ChromeDriver();
		driver.get("https://www.google.com");
	}
	
	public static void teardown() {
		driver.quit();
	}
}
