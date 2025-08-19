package testBase;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BrowserFactory {
	
	public WebDriver createBrowserInstance(String browser) {
		
		WebDriver driver = null;;
		
		if(browser.equalsIgnoreCase("chrome")) {
			
			driver = new ChromeDriver();
		}else if(browser.equalsIgnoreCase("firefox")){
			
			driver = new FirefoxDriver();
		}else {
			
			//driver = new EDriver();
		}
		
		return driver;
	}

}
