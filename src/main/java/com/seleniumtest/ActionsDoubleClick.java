package com.seleniumtest;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsDoubleClick {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub


		WebDriver driver = new ChromeDriver();
		driver.get("https://omayo.blogspot.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Thread.sleep(3000);
		
		WebElement clk = driver.findElement(By.id("testdoubleclick"));
		WebElement clk1 =  driver.findElement(By.xpath("//*[@id=\"myDropdown\"]/a[2]"));
		
		Actions a = new Actions(driver);
		a.doubleClick(clk).moveToElement(clk1).click().build().perform();
	}

}
