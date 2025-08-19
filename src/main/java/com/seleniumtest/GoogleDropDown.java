package com.seleniumtest;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleDropDown {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com");
		Thread.sleep(5000);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.id("APjFqb")).sendKeys("selenium");
		
		List<WebElement> ele = driver.findElements(By.xpath("//div[@class='mkHrUc']/descendant::div[@class='wM6W7d']/child::span"));
		
		for(WebElement i : ele) {
			
			if(i.getText().equalsIgnoreCase("selenium webdriver")) {
				try {
				 i.click();
			}catch (StaleElementReferenceException e) {
			  // Refresh the page
			  driver.navigate().refresh();

			  // Try to locate the element again
			  if(i.getText().equalsIgnoreCase("selenium webdriver")) {
					
					 i.click();
			  }
			}
		}
		
		}
		
		Thread.sleep(3000);
		driver.findElement(By.xpath("//span[@class='z1asCe E9hVAb']")).click();
		
	/*
		for(WebElement i : ele) {
			
			if(i.getText().equalsIgnoreCase("selenium webdriver")) {
				i.click();
				
			}
			}
			*/
	}

	}
