package com.seleniumtest;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebTables {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.opencart.com/admin/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.findElement(By.id("input-username")).sendKeys("demo");
		driver.findElement(By.id("input-password")).sendKeys("demo");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"modal-security\"]/div/div/div[1]/button")).click();
		
		driver.findElement(By.xpath("//li[@id='menu-customer']/a")).click();
		driver.findElement(By.xpath("//li[@id='menu-customer']/ul/li[1]")).click();
		Thread.sleep(2000);
		
		//*[@class='table table-bordered table-hover']//tbody//tr[4]//td[3]
		
		List<WebElement> columns = driver.findElements(By.xpath("//*[@class='table table-bordered table-hover']//tbody//tr//td[3]"));
		
		for(int i=0;i<10;i++) {
			
			if(columns.get(i).getText().equalsIgnoreCase("gorankrezic90@gmail.com")) {
				
				driver.findElement(By.xpath("//*[@class='table table-bordered table-hover']//tbody//tr["+i+"]//td[1]")).click();
				break;
			}
		}
		
		List<WebElement> pages = driver.findElements(By.xpath("//*[@class='pagination']//li//a[@class='page-link']"));
		
		for(int i=1;i<1899;i++) {
			
			
		}
	}

}
