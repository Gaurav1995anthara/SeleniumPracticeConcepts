package java_8_selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WD_Waits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		
		WebElement elements =   driver.findElement(By.name("q"));
		
		// traditional way 
		/*
		new WebDriverWait(driver, Duration.ofSeconds(10))
		.until(ExpectedConditions.visibilityOf(elements)).sendKeys("gaurav");
		*/
		
		new WebDriverWait(driver, Duration.ofSeconds(10))
		.until(d -> {
			d.navigate().refresh();
			return d.findElement(By.name("q"));
		}).sendKeys("jolly");
		
		
		
		
	}

}
