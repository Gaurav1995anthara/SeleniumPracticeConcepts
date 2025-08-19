package com.seleniumtest;

import java.time.Duration;
import java.util.HashMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DownloadFile {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		String location = System.getProperty("user.dir")+"\\Downloads\\";
				
		//C:\SDFS_workspace\seleniumtest\Downloads		
		HashMap preference = new HashMap();
		preference.put("download.default_directory", location);
		
		ChromeOptions options = new ChromeOptions();
		options.setExperimentalOption("prefs", preference);
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://file-examples.com/index.php/sample-documents-download/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//*[@id=\"table-files\"]/tbody/tr[1]/td[3]/a")).click();
	}

}
