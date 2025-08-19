package parallel_july;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DriverFactory {

	
	private static ThreadLocal<WebDriver> tlDriver = new ThreadLocal<WebDriver>();
	
	public static WebDriver initDriver(String browser) {
		
		tlDriver.set(new ChromeDriver());
		getDriver().get("");
		getDriver().manage().window().maximize();
		return getDriver();
		
	}
	
	public static WebDriver getDriver() {
		return tlDriver.get();
	}
	
	   public static void quitDriver() {
	        if (getDriver() != null) {
	            getDriver().quit();
	            tlDriver.remove();
	        }
	    }
}
