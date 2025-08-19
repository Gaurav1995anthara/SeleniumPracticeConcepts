package selenium_4;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Chrome_options {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Map<String,String> mobileEm = new HashMap<String,String>();
		mobileEm.put("deviceName", "iPhone X");
		
		ChromeOptions opt = new ChromeOptions();
		//opt.addArguments("--headless");   // to run in headless mode
		opt.setAcceptInsecureCerts(true);    // to escape non secure certificate
		//opt.addArguments("window-size=1400,1000");    // to set the window size
		opt.addArguments("incognito");    // to run in incognito mode
		
		opt.setExperimentalOption("excludeSwitches", Collections.singletonList("enable-automation"));
		opt.setExperimentalOption("mobileEmulation",mobileEm );  // to run in mobile mode
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver(opt);
		driver.get("https://selenium.dev/");
		
		System.out.println(driver.getTitle());
		
	}

}
