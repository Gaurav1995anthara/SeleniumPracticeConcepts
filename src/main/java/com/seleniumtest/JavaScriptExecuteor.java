package com.seleniumtest;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScriptExecuteor {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		//FirefoxDriver driver1 = new FirefoxDriver();
		driver.get("https://www.myntra.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		Thread.sleep(3000);
		
		//draw border or highlight the element
		WebElement border = driver.findElement(By.xpath("//*[@id=\"desktop-header-cnt\"]/div[2]/div[1]"));
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].style.border='3px solid green'", border);
		
		//title of the page
		JavascriptExecutor js1 = (JavascriptExecutor)driver;
		String title = js.executeScript("return document.title;").toString();
		System.out.println(title);
		
		
		/*
		  //Click
		WebElement clicks = driver.findElement(By.xpath("//div[@class='desktop-query']/input[@class='desktop-searchBar']"));
		JavascriptExecutor js2 = (JavascriptExecutor)driver;
		js2.executeScript("arguments[0].click();", clicks);
		*/
		
		/*
		//Alert with message
		JavascriptExecutor js3 = (JavascriptExecutor)driver;
		js3.executeScript("alert('this is gaurav')");
		*/
		
		/*
		//Navigate
		JavascriptExecutor js4 = (JavascriptExecutor)driver;
		js4.executeScript("history.go(0)");
		*/
		
		//scroll  down
		JavascriptExecutor js5 = (JavascriptExecutor)driver;
		js5.executeScript("window.scrollTo(0,document.body.scrollHeight)");
		
		Thread.sleep(4000);
		//scroll up
		JavascriptExecutor js6 = (JavascriptExecutor)driver;
		js6.executeScript("window.scrollBy(0,-document.body.scrollHeight)");
		
		
		//zoom
		
		JavascriptExecutor js7 = (JavascriptExecutor)driver;
		js7.executeScript("document.body.style.zoom='50%'");
		
		
		//prompt
		JavascriptExecutor js8 = (JavascriptExecutor)driver;
		js8.executeScript("prompt('what is your name?')");
		
		//confirmation
		JavascriptExecutor js9 = (JavascriptExecutor)driver;
		js9.executeScript("confirm('want to go nrxt ?')");
		
		//sendkeys
		//"arguments[0].value='HP'"
		
	}

}
