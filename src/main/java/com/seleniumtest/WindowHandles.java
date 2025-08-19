package com.seleniumtest;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowHandles {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		
		
		Set<String> win = driver.getWindowHandles();
		
		//1
		Iterator<String> itr = win.iterator();
		String parent = itr.next();
		String child =itr.next();
		
		System.out.println(driver.switchTo().window(child).getTitle());
		
		//2
			for(String i : win) {
			
			String titles = driver.switchTo().window(i).getTitle();
			
			if(titles.contains("Cyber Security Certification Exam")) {
				
				driver.findElement(By.xpath("//div[@class='form-field-select-wrapper']/select")).click();
			}
			}
	}

}
