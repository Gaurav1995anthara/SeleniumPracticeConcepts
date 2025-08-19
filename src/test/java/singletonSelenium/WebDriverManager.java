package singletonSelenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class WebDriverManager {

	private static WebDriverManager instance;
	private static ThreadLocal<WebDriver> tdriver = new ThreadLocal<>();
	private WebDriverManager() {}
	
	
	public  void initDriver(String browser) {
		switch(browser) {
		case "chrome" :
			tdriver.set(new ChromeDriver());
			break;
		case "firefox" :
			tdriver.set(new FirefoxDriver());
			break;
		default :
			throw new IllegalArgumentException("no sunch browser");
		}
	}
	
	
	public static WebDriverManager getInstance(String browser) {
		
		if(instance == null) {
			
			synchronized(WebDriverManager.class) {
			if(instance == null) {
				instance = new WebDriverManager();
			 }
			}

			if(tdriver.get()==null) {
				instance.initDriver(browser);
			}
		}
		return instance;
		
	}
	
	
	public static WebDriver getDriver() {
		return tdriver.get();
	}
	
	public static void quitBrowser() {
		if(tdriver.get()!=null) {
		tdriver.get().quit();
		tdriver.get().close();
		}
	}
}
