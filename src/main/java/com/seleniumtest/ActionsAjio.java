package com.seleniumtest;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsAjio {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.ajio.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		WebElement source =driver.findElement(By.xpath("//li[@data-test='li-MEN']/a"));
		WebElement catageory= driver.findElement(By.xpath("//li[@data-test='li-MEN']/descendant::li/child::a[text()='CATEGORIES']"));
		WebElement brands = driver.findElement(By.xpath("//li[@data-test='li-MEN']/descendant::li/child::a[text()='BRANDS']"));
		Actions a = new Actions(driver);
		a.moveToElement(source).moveToElement(catageory).moveToElement(brands).build().perform();
	}

}
