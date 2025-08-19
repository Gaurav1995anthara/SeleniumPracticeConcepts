package com.seleniumtest;

import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class W3school {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.w3schools.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.findElement(By.xpath("//a[@id='navbtn_certified']")).click();
		driver.findElement(By.xpath("//input[@id='filter-certified-input']")).sendKeys("c");
		
		List<WebElement> elements = driver.findElements(By.xpath("//div[@class='w3-col l4 m6']/child::div[@id='certified_backend_links_list']/child::div[@class='d-block']"));
		System.out.println(elements.size());
		for(WebElement ele :elements) {
			
			System.out.println(ele.getText());
			
			if(ele.getText().equalsIgnoreCase("Cyber Security Certificate Course")) {
				
				ele.click();
			}
		}
		//driver.navigate().to("https://campus.w3schools.com/collections/certifications/products/cyber-security-certificate");
		
		Set<String> win = driver.getWindowHandles();
		/*
		Iterator<String> itr = win.iterator();
		
		String parent = itr.next();
		String child =itr.next();
		
		System.out.println(driver.switchTo().window(child).getTitle());
		*/
		
		for(String i : win) {
			
			String titles = driver.switchTo().window(i).getTitle();
			
			if(titles.contains("Cyber Security Certification Exam")) {
				
				driver.findElement(By.xpath("//div[@class='form-field-select-wrapper']/select")).click();
			}
			
		}
		
		
		
		//driver.findElement(By.xpath("//div[@class='form-field-select-wrapper']/select")).click();
		
		/*
		Select a = new Select(driver.findElement(By.xpath("//select[@id='product-quantity-select']")));
		List<WebElement> opt = a.getOptions();
		for(WebElement i : opt) {
			System.out.println(i.getText());
			if(i.getText().equals(" 5 ")) {
				i.click();
			}
		}
		*/
		
		List<WebElement> io = driver.findElements(By.xpath("//div[@class='form-field-select-wrapper']/select/child::option"));
		
		for(WebElement t : io) {
			
			if(t.getText().equalsIgnoreCase("5")) {
				t.click();
			}
		}
	}

}
