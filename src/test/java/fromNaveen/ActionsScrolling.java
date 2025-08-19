package fromNaveen;

import java.util.Collections;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class ActionsScrolling {

	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {

		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-blink-features=AutomationControlled");
		options.setExperimentalOption("excludeSwitches", Collections.singletonList("enable-automation"));
		options.setExperimentalOption("useAutomationExtension", false);

		WebDriver driver = new ChromeDriver(options);
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		Thread.sleep(5000);
		
		Actions act = new Actions(driver);
		
		//partial scrolling
//		act.sendKeys(Keys.PAGE_DOWN).perform();
//		
//		Thread.sleep(2000);
//		
//		act.sendKeys(Keys.PAGE_UP).perform();
		
		//go to footer of the page:
		//windows: Keys.CONTROL
		//mac: Keys.COMMAND
//		act.sendKeys(Keys.COMMAND).sendKeys(Keys.END).perform();
//		Thread.sleep(2000);
//		//go to top of the page:
//		act.sendKeys(Keys.COMMAND).sendKeys(Keys.HOME).perform();

		//scroll to element:
		act
			.scrollToElement(driver.findElement(By.linkText("OpenCart")))
					.pause(200)
						.click(driver.findElement(By.linkText("OpenCart")))
							.build().perform();
		

		
	}
}
