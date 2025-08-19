package com.seleniumtest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Testing {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().fullscreen();
		/*
		JavascriptExecutor js= (JavascriptExecutor) driver;
		String url = "https://www.google.com";
		String script = "window.location = \'"+url+"\'";
		js.executeScript(script);
		System.out.println(driver.getCurrentUrl());
		
		*/
		
		
		driver.get("https://www.interviewbit.com/java-collections-interview-questions/");
		
		WebElement tgname = driver.findElement(By.tagName("title"));
		System.out.println(tgname); // [[ChromeDriver: chrome on windows (f5fd5f9685279d92ba718c5e0822a63c)] -> tag name: title]
		System.out.println(tgname.getAttribute("textContent"));   // Top Java Collections Interview Questions (2024) - InterviewBit
		
		WebElement txt = driver.findElement(By.xpath("//*[@id=\"ibpp-header-section\"]/div[1]/a/img"));
		txt.click();
		WebElement txts = driver.findElement(By.xpath("/html/body/div[2]/div[1]/div[2]/div/b"));
		System.out.println(txts.getText());
		
		
	}

}
