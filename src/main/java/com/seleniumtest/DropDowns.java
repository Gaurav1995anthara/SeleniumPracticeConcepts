package com.seleniumtest;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DropDowns {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
//		driver.get("https://demo.mobiscroll.com/jquery/select/data-sources#");
		driver.get("https://admirhodzic.github.io/multiselect-dropdown/demo.html");
		driver.manage().window().maximize();
		Thread.sleep(5000);
		
		ArrayList<String> ar = new ArrayList<String>();
		ar.add("Volvo");
		ar.add("Lexus");
		
	List<WebElement> ele = 	driver.findElements(By.xpath("(//select[@name='field1']/following::div[@class='multiselect-dropdown']/child::div/child::div)[1]/child::div/child::label"));
	driver.findElement(By.xpath("//div[@class='multiselect-dropdown'][1]")).click();

	int si = ele.size();
	System.out.println(si);
	
	List<WebElement> cli = driver.findElements(By.xpath("(//select[@name='field1']/following::div[@class='multiselect-dropdown']/child::div/child::div)[1]/child::div"));
	
	for(int i=0;i<si;i++) {
		
		if(cli.get(i).getAttribute("class").equalsIgnoreCase("checked")) {
			{
				cli.get(i).click();
			}
	}
	
	}
	Thread.sleep(3000);
	
	
	
	for(int i=0;i<si;i++) {
		
		if(ar.contains(ele.get(i).getText())){
			ele.get(i).click();
		}
		
	}
	
	}

}
