package com.seleniumtest;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindoHandlingNaveenExample {

	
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
		
		
		
		/*
		 OrangeHRM

OrangeHRM (@orangehrm) / X
OrangeHRM | LinkedIn
OrangeHRM HR Software | OrangeHRM
OrangeHRM - World's Most Popular Opensource HRIS | Secaucus NJ | Facebook
		 */
		
		
		boolean windows = SwitchWindow(driver,arr,"OrangeHRM HR Software | OrangeHRM");
		CloseWin(driver,arr);
		
	}

	
	public static boolean SwitchWindow(WebDriver driver,List<String> arr, String title) {
		
		for(String i :arr) {
			
			String gotTitle = driver.switchTo().window(i).getTitle();
			if(gotTitle.equalsIgnoreCase(title)) {
				System.out.println("perform required action");
				return true;
			}
			
		}
		return false;
		
	}
	public static void CloseWin(WebDriver driver,List<String> arr) {
		int k=0;
		for(String j:arr) {
			k++;
			if(k==2 || k==3) {
				driver.switchTo().window(j).getTitle();
			}
			
		}
		
	}
	
}
