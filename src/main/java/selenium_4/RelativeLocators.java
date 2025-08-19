package selenium_4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class RelativeLocators {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		/*
		 * above
		 * below
		 * near
		 * toRightOf
		 * toLeftOf
		 */
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		
		driver.manage().window().maximize();
		
		driver.findElement(By.id("email")).clear();
		driver.findElement(By.id("pass")).clear();
		
	
		
		driver.findElement(RelativeLocator.with(By.id("email")).above(By.id("pass"))).sendKeys("gaurav");
		driver.findElement(RelativeLocator.with(By.id("pass")).below(By.id("email"))).sendKeys("hellllll");
		Thread.sleep(2000);
	
		//driver.findElement(By.xpath("//*[contains(@class, '_9lsb')]")).click();
		driver.findElement(RelativeLocator.with(By.xpath("//*[contains(@class, '_9lsb')]")).near(By.id("pass"))).click();
	}

}
