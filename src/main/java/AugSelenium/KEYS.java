package AugSelenium;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class KEYS {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/login/");
		
		WebElement email = driver.findElement(By.id("email"));
		WebElement pass =driver.findElement(By.id("pass"));
		
		email.clear();
		pass.clear();
		
		email.sendKeys("gaurav");
		Thread.sleep(2000);
	//	email.sendKeys(Keys.chord(Keys.CONTROL, "A", Keys.CONTROL, "C", Keys.CLEAR ,Keys.TAB, Keys.CONTROL, "V"));
		
		
	}

}
