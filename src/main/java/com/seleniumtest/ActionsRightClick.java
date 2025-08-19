package com.seleniumtest;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsRightClick {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://swisnl.github.io/jQuery-contextMenu/demo.html");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Thread.sleep(3000);
		
		WebElement cl = driver.findElement(By.xpath("/html/body/div/section/div/div/div/p/span"));
		WebElement quit = driver.findElement(By.xpath("/html/body/ul/li[7]/span"));
		
		Actions a = new Actions(driver);
		a.contextClick(cl).click(quit).build().perform();
		
	}

}
