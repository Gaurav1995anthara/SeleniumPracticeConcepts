package com.seleniumtest;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DatePicker {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.makemytrip.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		Thread.sleep(7000);
		
		driver.findElement(By.xpath("//p[@data-cy='departureDate']//span[@class='shortYear']")).click();
		
		String month = "July";
		String year = "2024";
		String day = "20";
		
		while(true) {
			
			String datepick = driver.findElement(By.xpath("(//div[@class='DayPicker-Month']/div[@class='DayPicker-Caption']/div)[1]")).getText();
			
			String arr[] = datepick.split(" ");
			String months = arr[0];
			String years = arr[1];
			
			if(months.equalsIgnoreCase(month) && years.equalsIgnoreCase(year)) {
				break;
			}else {
				driver.findElement(By.xpath("//*[@id=\"top-banner\"]/div[2]/div/div/div/div[2]/div[1]/div[3]/div[1]/div/div/div/div[2]/div/div[1]/span[2]")).click();
			}
		}
		
		//date
		
		List<WebElement> dates = driver.findElements(By.xpath("//div[@class='DayPicker-Months']/child::div[1]/child::div[3]/child::div/child::div/child::div/child::p[1]"));
		
		
		for(WebElement i : dates) {
			System.out.println(i.getText());
			if(i.getText().equalsIgnoreCase(day)) {
				i.click();
			}
		}
		
	}

}
