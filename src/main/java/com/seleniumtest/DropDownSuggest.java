package com.seleniumtest;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DropDownSuggest {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.makemytrip.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		Thread.sleep(4000);
		
		driver.findElement(By.xpath("//span[@class='lbl_input appendBottom10']/following-sibling::input[@id='fromCity']")).click();
		Thread.sleep(4000);
		WebElement ans = driver.findElement(By.xpath("//input[@placeholder='From']"));
		ans.sendKeys("ind");
		 Thread.sleep(4000);
	/*	
		List<WebElement> ele = driver.findElements(By.xpath("//ul[@class='react-autosuggest__suggestions-list']/li/div/div/p[@class='font14 appendBottom5 blackText']"));
		Thread.sleep(4000);
		for(WebElement i : ele) {
			System.out.println(i.getText());
			if(i.getText().equalsIgnoreCase("Belgaum, India")) {
				i.click();
				break;
			}
		}
		*/
		/*
		 for(int i=1;i<=5;i++) {
			 Thread.sleep(2000);
			 ans.sendKeys(Keys.ARROW_DOWN);
		 }
		
		 ans.sendKeys(Keys.ENTER);
		 */
		 List<WebElement> ele = driver.findElements(By.xpath("//ul[@class='react-autosuggest__suggestions-list']/descendant::div[@class='calc60']/child::p[@class='font14 appendBottom5 blackText']/following-sibling::p[@class='font12 greyText appendBottom3']"));
		 
		 
			for(WebElement i : ele) {
				Thread.sleep(2000);
				 ans.sendKeys(Keys.ARROW_DOWN);
				if(i.getText().equalsIgnoreCase("Kandla Airport")) {
					Thread.sleep(2000);
					 ans.sendKeys(Keys.ENTER);
				}
			}
		 		 
			
		
	}

}
