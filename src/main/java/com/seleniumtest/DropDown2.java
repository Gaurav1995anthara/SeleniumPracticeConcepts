package com.seleniumtest;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDown2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://formstone.it/components/dropdown/demo/");
		driver.manage().window().maximize();
		
		driver.findElement(By.id("demo_basic-dropdown")).click();
		
		Select a = new Select(driver.findElement(By.id("demo_basic")));
		a.selectByVisibleText("Two");
	
		
		System.out.println(driver.findElement(By.id("demo_disabled")).isEnabled());
		
		driver.findElement(By.id("demo_groups-dropdown")).click();
	//	Select s = new Select(driver.findElement(By.id("demo_groups")));
	//	s.selectByVisibleText("Seven");
		
		
		List<WebElement> ans = driver.findElements(By.xpath("//button[@id='demo_groups-dropdown-selected']/following-sibling::div/child::div/following-sibling::div/child::button[@class='fs-dropdown-item']"));
		
		for(WebElement i : ans) {
			//System.out.println(i.getText());
			
			if(i.getText().equalsIgnoreCase("ten")) {
				
				i.click();
				Thread.sleep(2000);
			}
		}
		
		Thread.sleep(3000);
		
		List<WebElement> elements = driver.findElements(By.xpath("//select[@id='demo_multiple']/following-sibling::div/child::div[@class='fs-scrollbar-bar']/following-sibling::div/child::button"));
		for(WebElement elec : elements) {
			
			if(elec.getText().equalsIgnoreCase("Four")) {
				
				elec.click();
			}
		}
		
		
		
		

	}

}
