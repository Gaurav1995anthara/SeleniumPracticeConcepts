package com.seleniumtest;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		// driver.findElement(By.xpath("//a[@data-csa-c-slot-id='nav_cs_4']/ancestor::div[@id='nav-main']/preceding-sibling::div[@id='nav-belt']/descendant::input[@id='twotabsearchtextbox']")).sendKeys("mobile");
		// List<WebElement> mob =
		// driver.findElements(By.xpath("//div[@class='two-pane-results-container']/descendant::div[@class='s-suggestion-container']/div[@class='s-suggestion
		// s-suggestion-ellipsis-direction']"));
		// System.out.println(ele.size());
		// Thread.sleep(2000);
		// System.out.println(mob.size());
		
		/*
		 * 
		 * //xpath
		//input[@id='twotabsearchtextbox']
		
		//contains
		//input[contains(@id,'twotabsearchtextbox')]
		
		//and , or
		//input[@id='twotabsearchtextbox' or @class='nav-input nav-progressive-attribute']
		//input[@id='twotabsearchtextbox' and @class='nav-input nav-progressive-attribute']
		
		//starts-with
		//input[starts-with(@name,'pass')]
		
		//text
		//button[text()='Free Sign Up']
		
		
//-------------------------------------------------
		
		//css with child
		
		driver.findElement(By.cssSelector("input[id='twotabsearchtextbox']:nth-child(2)"));
		 */
		driver.findElement(By.xpath("//span[@id='nav-link-accountList-nav-line-1']")).click();
		driver.findElement(By.id("ap_email")).sendKeys("gauravanthara@gmail.com");
		driver.findElement(By.id("continue")).click();
		driver.findElement(By.id("ap_password")).sendKeys("Gapooma@47");
		driver.findElement(By.id("signInSubmit")).click();
		List<WebElement> list = driver.findElements(By.xpath(
				"//ul[@class='a-unordered-list a-nostyle a-horizontal feed-carousel-shelf _deals-shoveler-v2_style_list__pjYuB']/li"));
		Thread.sleep(2000);
		System.out.println(list.size());

		List<WebElement> aa = driver.findElements(By.xpath(
				"//ul[@class='a-unordered-list a-nostyle a-horizontal feed-carousel-shelf _deals-shoveler-v2_style_list__pjYuB']/li/descendant::div[@class='a-section a-spacing-none']/descendant::span[@class='a-truncate-cut']"));
		for (WebElement a : aa) {
			System.out.println(a.getText());
		}
	}

}
