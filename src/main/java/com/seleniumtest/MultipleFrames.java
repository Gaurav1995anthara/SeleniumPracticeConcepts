package com.seleniumtest;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleFrames {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/nested_frames");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		int total = driver.findElements(By.tagName("frame")).size();
		System.out.println(total);
		int s = 0;
		int index = 0;
		
		//using index
		
		for(int i=0;i<total;i++) {
			
			driver.switchTo().frame(i);
			s = driver.findElements(By.xpath("/html/body")).size();
			
			if(s>0) {
				index = s;
				driver.switchTo().parentFrame();
				break;
			}
			
			driver.switchTo().parentFrame();
		}
		
		System.out.println(index);
		driver.switchTo().frame(index);
		System.out.println(driver.findElement(By.xpath("/html/body")).getText());
	}

}
