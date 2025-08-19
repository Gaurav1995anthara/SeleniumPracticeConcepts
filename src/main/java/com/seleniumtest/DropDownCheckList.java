package com.seleniumtest;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DropDownCheckList {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://admirhodzic.github.io/multiselect-dropdown/demo.html");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		Thread.sleep(5000);

		driver.findElement(By.xpath("//div[@class='multiselect-dropdown'][1]")).click();
		List<WebElement> cli = driver.findElements(By.xpath(
				"(//select[@name='field1']/following::div[@class='multiselect-dropdown']/child::div/child::div)[1]/child::div"));

		for (int i = 0; i < cli.size(); i++) {

			if (cli.get(i).getAttribute("class").equalsIgnoreCase("checked")) {
				{
					cli.get(i).click();
				}
			}

		}
		
		Thread.sleep(3000);
		checkbox(driver,"Volvo");
		//checkbox(driver,"Volvo","Lexus");
		//checkbox(driver,"all");
		
	}
	
	public static void checkbox(WebDriver driver, String... value) {
		
		List<WebElement> ele = 	driver.findElements(By.xpath("(//select[@name='field1']/following::div[@class='multiselect-dropdown']/child::div/child::div)[1]/child::div/child::label"));
		
		if(!value[0].equals("all")) {
			
			for(WebElement item : ele) {
				
				String text = item.getText();
				
				for(String val : value) {
					
					if(val.equalsIgnoreCase(text)) {
						
						item.click();
					}
				}
				
			}
			
		}else {
			
			for(WebElement al : ele) {
				
				String result = al.getText();
				al.click();
			}
		}
		
	}

}
