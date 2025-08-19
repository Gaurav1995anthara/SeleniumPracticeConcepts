package com.seleniumtest;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.myntra.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		WebElement women = driver.findElement(By.xpath("//a[@data-group='men']"));
		List<WebElement> all = driver.findElements(By.xpath("//a[@data-group='men']/parent::div[@class='desktop-navLink']/descendant::li/a"));
		Actions a = new Actions(driver);
		a.moveToElement(women).build().perform();
	//	String p = "(//a[@data-group='men']/parent::div[@class='desktop-navLink']/descendant::li/a)";
		
	
		for(WebElement i : all) {
			
			if(i.getText().equalsIgnoreCase("Sports Shoes")) {
				
				//a.moveToElement(women).click(i).build().perform();
				a.moveToElement(women).keyDown(Keys.CONTROL).click(i).keyUp(Keys.CONTROL).build().perform();
				
			}
			
		}
		
		
		
		
		
		/*
		String p = "(//a[@data-group='men']/parent::div[@class='desktop-navLink']/descendant::li/a)";
		for(int i=0;i<all.size();i++) {
			
			String elements = p+"["+i+"]";
			if(all.get(i).getText().equalsIgnoreCase("Sports Shoes")) {
				WebElement pp = driver.findElement(By.xpath(elements));
				a.moveToElement(women).click(pp).build().perform();
				//a.moveToElement(women).keyDown(Keys.CONTROL).click(i).keyUp(Keys.CONTROL).build().perform();
			}
		}
		*/
	}

}
