package fromNaveen;

import java.util.Collections;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class ActionsScrollingLearn {

	static WebDriver driver;
	
	public static void main(String[] args) throws InterruptedException {
		
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-blink-features=AutomationControlled");
		options.setExperimentalOption("excludeSwitches", Collections.singletonList("enable-automation"));
		options.setExperimentalOption("useAutomationExtension", false);

		WebDriver driver = new ChromeDriver(options);
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		Thread.sleep(3000);
		
		Actions act = new Actions(driver);
	
		/*
		act.scrollToElement(driver.findElement(By.linkText("Specials")))
		.pause(5000)
		.click(driver.findElement(By.linkText("Specials"))).build().perform();
		
		*/
		
		 act.sendKeys(Keys.PAGE_DOWN).build().perform();
		
		Thread.sleep(3000);
		
		 act.sendKeys(Keys.PAGE_UP).build().perform();
		
		
		 /*
		act.sendKeys(Keys.CONTROL).sendKeys(Keys.END).build().perform();
		
		Thread.sleep(3000);
		
		act.sendKeys(Keys.CONTROL).sendKeys(Keys.HOME).perform();
		*/
		
		 
		 By name = By.className("");
	}

}
