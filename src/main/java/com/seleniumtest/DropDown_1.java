package com.seleniumtest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDown_1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.mobiscroll.com/jquery/select/data-sources#");
		driver.manage().window().maximize();
		Thread.sleep(5000);
		
		driver.findElement(By.xpath("//input[@id='data-sources-html-input']")).click();
		WebElement ele = driver.findElement(By.xpath("//select[@id='data-sources-html']"));
		Thread.sleep(3000);
		Select s = new Select(ele);
		s.selectByValue("3");
		
	}

}
