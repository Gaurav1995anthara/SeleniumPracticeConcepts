package dock;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.CapabilityType;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;

public class Exe {

	
	@Test
	public void test1() throws MalformedURLException {
		
		String browserName = "chrome"; // Change as needed
	    DesiredCapabilities capabilities = new DesiredCapabilities();
	    
	    capabilities.setCapability(CapabilityType.BROWSER_NAME, browserName);
		WebDriver driver = new RemoteWebDriver(new URL("http://localhost:4444/wd/hub") , capabilities);
		driver.get("https://www.amazon.com");
		System.out.println(driver.getTitle());
		driver.quit();
		
	}
	
	@Test
	public void test2() throws MalformedURLException {
		
		String browserName = "firefox"; // Change as needed
	    DesiredCapabilities capabilities = new DesiredCapabilities();
	    capabilities.setCapability(CapabilityType.BROWSER_NAME, browserName);
		WebDriver driver = new RemoteWebDriver(new URL("http://localhost:4444/wd/hub") , capabilities);
		driver.get("https://www.flipkart.com");
		System.out.println(driver.getTitle());
		driver.quit();
		
	}
	
	@Test
	public void test3() throws MalformedURLException {
		
		String browserName = "chrome"; // Change as needed
	    DesiredCapabilities capabilities = new DesiredCapabilities();
	    capabilities.setCapability(CapabilityType.BROWSER_NAME, browserName);
		WebDriver driver = new RemoteWebDriver(new URL("http://localhost:4444/wd/hub") , capabilities);
		driver.get("https://www.google.com");
		System.out.println(driver.getTitle());
		driver.quit();
		
	}
	
	
	
	
	/*
	
	  @Test
	    public void test4() throws MalformedURLException {
	        ChromeOptions options = new ChromeOptions();
	        options.addArguments("--no-sandbox", "--disable-dev-shm-usage", "--headless=new", "--disable-gpu");
	        WebDriver driver = new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"), options);
	        driver.get("https://www.amazon.com");
	        System.out.println(driver.getTitle());
	        driver.quit();
	    }
	  
	  @Test
	    public void test5() throws MalformedURLException {
	        ChromeOptions options = new ChromeOptions();
	        options.addArguments("--no-sandbox", "--disable-dev-shm-usage", "--headless=new", "--disable-gpu");
	        WebDriver driver = new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"), options);
	        driver.get("https://www.flipkart.com");
	        System.out.println(driver.getTitle());
	        driver.quit();
	    }

	    @Test
	    public void test6() throws MalformedURLException {
	        ChromeOptions options = new ChromeOptions();
	        options.addArguments("--no-sandbox", "--disable-dev-shm-usage", "--headless=new", "--disable-gpu");
	        WebDriver driver = new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"), options);
	        driver.get("https://www.google.com");
	        System.out.println(driver.getTitle());
	        driver.quit();
	    }
	    
	    */
}
