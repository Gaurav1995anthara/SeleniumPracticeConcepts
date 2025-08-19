package com.seleniumtest;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenShotss {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		
		
		WebDriver driver = new ChromeDriver();
		//FirefoxDriver driver1 = new FirefoxDriver();
		driver.get("https://www.myntra.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		//DisAdvantage
		//ScreenShot taking using selenium will not include the  URL of application
		//ScreenShot taking using selenium cannot take ScreenShot of displayed Alerts
		
		/*
		File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(src, new File("./Screenshots/gv.png"));
		*/
		
		TakesScreenshot ts = (TakesScreenshot)driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File tar = new File(".//Screenshots/pp.png");
		FileUtils.copyFile(src, tar);
				
	
		
		//------------------------------------------------------------------------
		
		//We can also use FileHandler instead of FileUtils, because FileUtils comes from apache commons 
		// but FileHandler comes from selenium itself.
		// If we are using FileHandler we need to create a screenshot taken(TakesScreenPic) folder in the project
		/*
		File src1 = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(src1, new File("./TakesScreenPic/gv1.png"));
		*/
		
		//------------------------------------------------------------------------
		
		//Take ScreenShot 0f particular element
		WebElement logo = driver.findElement(By.xpath("//*[@id=\"desktop-header-cnt\"]/div[2]/div[1]/a"));
		File src2 =logo.getScreenshotAs(OutputType.FILE);
		FileHandler.copy(src2, new File("./TakesScreenPic/gv3.png"));
		
		
		
	}

}
