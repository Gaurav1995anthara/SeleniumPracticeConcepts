package com.seleniumtest;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DatePickerUsingJavaScriptExecutator {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.makemytrip.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		Thread.sleep(7000);
		//method1
		JavascriptExecutor jse = ((JavascriptExecutor)driver);
		jse.executeScript("document.getElementByID().value=''",);
		
		//method2
		//we can also send using sendKeys()
	}

}
