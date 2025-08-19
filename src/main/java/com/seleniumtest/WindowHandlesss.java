package com.seleniumtest;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowHandlesss {

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		WebDriver driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		String parent = driver.getWindowHandle();
		
		driver.findElement(By.xpath("//a[text()='OrangeHRM, Inc']")).click();
		driver.findElement(By.xpath("//a[@target='_blank'][1]")).click();
		driver.findElement(By.xpath("//a[@target='_blank'][2]")).click();
		driver.findElement(By.xpath("//a[@target='_blank'][3]")).click();
		driver.findElement(By.xpath("//a[@target='_blank'][4]")).click();
		
		Set<String> list = driver.getWindowHandles();
		ArrayList<String> arr = new ArrayList<String>(list);
		
		goWin(driver,arr,"OrangeHRM - World's Most Popular Opensource HRIS | Secaucus NJ | Facebook");
		closeChild(driver,arr,parent);
	}

	public static void goWin(WebDriver driver,List<String> arr,String title) {
		
		for(String i : arr) {
			
			String result = driver.switchTo().window(i).getTitle();
			if(result.equalsIgnoreCase(title)) {
				System.out.println("continue");
			}
		}
		
	}
	
	public static void closeChild(WebDriver driver,List<String> arr,String parent) {
		
		for(String j : arr) {
			
			if(!j.equals(parent)) {
				driver.switchTo().window(j).close();
			}
		}
		
	}
	
}
