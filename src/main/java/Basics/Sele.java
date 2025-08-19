package Basics;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Sele {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//WebDriver driver = new ChromeDriver();
		WebDriver driver = new FirefoxDriver();
		//driver.manage().window().fullscreen();
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
		/*
		JavascriptExecutor js= (JavascriptExecutor) driver;
		String url = "https://www.google.com";
		String script = "window.location = \'"+url+"\'";
		js.executeScript(script);
		System.out.println(driver.getCurrentUrl());
		
		*/
		
		driver.get("https://www.google.com");
		//driver.get("https://www.interviewbit.com/java-collections-interview-questions/");
		
		WebDriverWait webDriverWaitWithDefaulPolling = new WebDriverWait(driver, Duration.ofSeconds(30));
		
		Alert aa = driver.switchTo().alert();
		
		driver.switchTo().window(null);
		driver.switchTo().frame(0);
		
	}

}
