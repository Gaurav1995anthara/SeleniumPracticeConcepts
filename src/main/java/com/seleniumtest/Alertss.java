package com.seleniumtest;

import java.time.Duration;
import java.util.Collections;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Alertss {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		//NoAlertPresentException if alert is not present
		//Alert pa = driver.switchTo().alert();
		
		//Alert
		WebElement alertt = driver.findElement(By.xpath("//button[text()='Click for JS Alert']"));
		alertt.click();
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.alertIsPresent());
		
		Alert a = driver.switchTo().alert();
		System.out.println(a.getText());
		a.accept();
		
		Thread.sleep(2000);
		//Alertpop
		WebElement alertpop = driver.findElement(By.xpath("//button[text()='Click for JS Confirm']"));
		alertpop.click();
		Alert aa = driver.switchTo().alert();
		System.out.println(aa.getText());
		aa.dismiss();
		
		//Alert prompt
		Thread.sleep(2000);
		WebElement alertprompt = driver.findElement(By.xpath("//button[text()='Click for JS Prompt']"));
		alertprompt.click();
		Alert aaa = driver.switchTo().alert();
		System.out.println(aaa.getText());
		aaa.sendKeys("gaurav");
		aaa.accept();
		
		
		
		
		
		
	}

	

}
