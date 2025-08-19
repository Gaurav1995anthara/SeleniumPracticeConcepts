package com.seleniumtest;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Frames {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		WebDriver driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/iframe");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		
		// 3 types:::
		// 1. using index
		// 2. using name or id
		// 3. using WebElement
		driver.switchTo().frame("mce_0_ifr");
		
		driver.findElement(By.xpath("//*[@id=\"tinymce\"]/p")).clear();
		
		driver.findElement(By.xpath("//*[@id=\"tinymce\"]/p")).sendKeys("gaurav");
		
		//driver.switchTo().defaultContent();
		//or
		driver.switchTo().parentFrame();
		
		driver.findElement(By.xpath("//span[text()='File']")).click();
	}

}
