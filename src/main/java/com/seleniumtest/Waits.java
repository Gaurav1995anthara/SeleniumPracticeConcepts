package com.seleniumtest;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.github.dockerjava.api.exception.NotFoundException;
import com.google.common.base.Function;

public class Waits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://formstone.it/components/dropdown/demo/");
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20), Duration.ofSeconds(10));
		WebElement element = wait.until(ExpectedConditions.visibilityOf(ele));
		element.click();
		
		 wait.until(ExpectedConditions.ele
		
		FluentWait<WebDriver> waits = new FluentWait<>(driver);
		wait.withTimeout(Duration.ofSeconds(30))  // Maximum wait time
        .pollingEvery(Duration.ofSeconds(5))  // Interval to check condition
        .ignoring(NoSuchElementException.class); // Ignored exception
		
		WebElement elementss = wait.until(new Function<WebDriver, WebElement>() {
		    public WebElement apply(WebDriver driver) {
		        return driver.findElement(By.id("some-id"));
		    }
		});
		
		
		WebElement pk = wait.until(new Function<WebDriver, WebElement>(){
			
			public WebElement apply(WebDriver driver) {
				return driver.findElement(By.id("some-id"));
			}
		});
		
		WebElement ans = wait.until(new Function<WebDriver, WebElement>(){
			
			public WebElement apply(WebDriver driver) {
				return driver.findElement(By.id(""));
			}
		}
				);
		
		
		
		
		FluentWait<WebDriver> waits1 = new FluentWait<>(driver);
		waits1.withTimeout(Duration.ofSeconds(10))
		.pollingEvery(Duration.ofSeconds(2))
		.ignoring(NotFoundException.class)
		.withMessage("");
		
		
		
		WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(20), Duration.ofSeconds(10));
		
		wait2.until(new Function<WebDriver,WebElement>(){

			@Override
			public WebElement apply(WebDriver input) {
				// TODO Auto-generated method stub
				return null;
			}
			
		}
		);
	}

}
