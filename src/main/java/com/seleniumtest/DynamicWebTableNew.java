package com.seleniumtest;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DynamicWebTableNew {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demo.opencart.com/admin/");
		
		driver.findElement(By.id("input-username")).clear();
		driver.findElement(By.id("input-username")).sendKeys("demo");
		
		driver.findElement(By.id("input-password")).clear();
		driver.findElement(By.id("input-password")).sendKeys("demo");
		
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//*[@class='btn btn-primary']")).click();
		
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//*[@id='menu']//li[@id='menu-customer']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id='menu-customer']//ul//li//a[(text()='Customers')]")).click();
		Thread.sleep(1000);
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@class='breadcrumb']//li/following-sibling::li//a[(text()='Customers')]")));
		
		WebElement nextButton = driver.findElement(By.xpath("//*[@class='col-sm-6 text-start']//ul//li//a[(text()='>')]"));
		int h=0;
		while(h <= 1539) {
		
		int row = driver.findElements(By.xpath("//*[@class='table table-bordered table-hover']//tbody//tr")).size();
		int col =driver.findElements(By.xpath("//*[@class='table table-bordered table-hover']//tbody//tr[1]//td")).size();
		
		for(int i=1;i<=row;i++) {
			
			for(int j=1; j<=col; j++) {
				
			String ans = driver.findElement(By.xpath("//*[@class='table table-bordered table-hover']//tbody//tr["+i+"]//td["+j+"]")).getText();
			
			if(ans.equalsIgnoreCase("user5@xyz.com")) {
				driver.findElement(By.xpath("//*[@class='table table-bordered table-hover']//tbody//tr["+i+"]//td[1]")).click();
				Thread.sleep(1000);
				break;
			}
			}
			
		}
		
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", nextButton);
		Thread.sleep(500); // Optional: Allow time for the scroll
		nextButton.click();
		h++;
		
		}
		
		
		
		
	}

}
