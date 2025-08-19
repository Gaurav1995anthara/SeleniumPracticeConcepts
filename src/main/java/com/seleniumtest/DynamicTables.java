package com.seleniumtest;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DynamicTables {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.opencart.com/admin/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("input-username")).clear();
		driver.findElement(By.id("input-username")).sendKeys("demo");
		driver.findElement(By.id("input-password")).clear();
		driver.findElement(By.id("input-password")).sendKeys("demo");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"modal-security\"]/div/div/div[1]/button")).click();
		
		driver.findElement(By.xpath("//li[@id='menu-customer']/a")).click();
		driver.findElement(By.xpath("//li[@id='menu-customer']/ul/li[1]")).click();
		Thread.sleep(2000);
		
		String pages = driver.findElement(By.xpath("//div[@class='col-sm-6 text-end']")).getText();
		System.out.println(pages);   //Showing 1 to 10 of 17481 (1749 Pages)
		
		int start = pages.indexOf("(");
		int end = pages.indexOf("Pages");
		
		System.out.println(start);
		System.out.println(end);
		
		String totalPages = pages.substring(start+1, end-1);
		System.out.println(totalPages);
		
		
		int totalpage = Integer.parseInt(totalPages);
		
		Thread.sleep(3000);
		
		/*
		for(int i=1;i<=5;i++) {
			Thread.sleep(2000);
			//driver.findElement(By.xpath("(//ul[@class='pagination']/li/a)["+i+"]")).click();
		WebElement activePage = driver.findElement(By.xpath("//ul[@class='pagination']//li//span"));
		activePage.click();
		
		int rowsinpage = driver.findElements(By.xpath("//table[@class='table table-bordered table-hover']//tbody//tr")).size();
		System.out.println(rowsinpage);
		
		String all = Integer.toString(i+1);
		driver.findElement(By.xpath("//ul[@class='pagination']//li/a[text()='"+all+"']")).click();
		
		}
		
		*/
		
		String name = "ravisalde99@gmail.com";
		int g;
		for(int j=1;j<=5;j++) {
			Thread.sleep(2000);
		WebElement activePage = driver.findElement(By.xpath("//ul[@class='pagination']//li//span"));
		activePage.click();
		
		List<WebElement> names = driver.findElements(By.xpath("//table[@class='table table-bordered table-hover']//tbody/tr/td[3]"));
		g=1;
		for(WebElement k :names)
		{
			
		if(k.getText().equalsIgnoreCase(name)) {
			
			WebElement cc = driver.findElement(By.xpath("//table[@class='table table-bordered table-hover']//tbody/tr["+g+"]/td[1]"));
			Thread.sleep(2000);
			cc.click();
			break;
			
		}
		g++;
		}
		String all = Integer.toString(j+1);
		driver.findElement(By.xpath("//ul[@class='pagination']//li/a[text()='"+all+"']")).click();
		}
		
		
		driver.quit();
	}

}
