package com.seleniumtest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ToolTip {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		/*
		driver.get("https://www.browserstack.com/guide/verify-tooltip-in-selenium");
		WebElement logo = driver.findElement(By.className("bstack-mm-logo"));
		
		String ans = logo.getAttribute("title");
		System.out.println(ans);
		
		*/
		
		//ome more type
		
		driver.get("https://demo.guru99.com/test/tooltip.html");
		WebElement download = driver.findElement(By.id("download_now"));
		
		Actions action = new Actions(driver);
		action.moveToElement(download).build().perform();
		
		WebElement download1 = driver.findElement(By.xpath("//*[@id=\"demo_content\"]/div/div/div/table/tbody/tr[1]/td[2]"));
		System.out.println(download1.getText());
	}

}
