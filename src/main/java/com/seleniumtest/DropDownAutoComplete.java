package com.seleniumtest;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DropDownAutoComplete {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.twoplugs.com/");
		Thread.sleep(7000);
		
		driver.findElement(By.xpath("//a[text()='Live Posting']")).click();
		Thread.sleep(3000);
		WebElement ans = driver.findElement(By.id("autocomplete"));
		ans.clear();
		ans.sendKeys("india");
		String text;
		
		do {
			
			ans.sendKeys(Keys.ARROW_DOWN);
			text = ans.getAttribute("value");
			
			if(text.equalsIgnoreCase("Indiana, USA")) {
				ans.sendKeys(Keys.ENTER);
				break;
			}
			
			
		}while(!text.isEmpty());
		

	}

}
