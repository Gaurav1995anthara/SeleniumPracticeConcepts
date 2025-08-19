package com.seleniumtest;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaticTable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub


		WebDriver driver = new ChromeDriver();
		
		driver.get("https://omayo.blogspot.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		/*
		
		//Print the table heading
		List<WebElement> Heading = driver.findElements(By.xpath("//table[@id='table1']/thead/tr/th"));
		System.out.println("--Table Heading--");
		for(WebElement e : Heading) {
			System.out.println(e.getText());
		}
		
		//Print Number of rows in a Table
		List<WebElement> NoOfRows = driver.findElements(By.xpath("//table[@id='table1']/tbody/tr"));
		System.out.println("Number of rows" +NoOfRows.size());
		
		
		//Print Number of Columns in a Table
		List<WebElement> NoOfColumns = driver.findElements(By.xpath("//table[@id='table1']/thead/tr/th"));
		System.out.println("Number of Columns" +NoOfColumns.size());
		
		//Print the table data in the first row
		List<WebElement> FirstRow = driver.findElements(By.xpath("//table[@id='table1']/tbody/tr[1]/td"));
		System.out.println("--First Row--");
		for(WebElement i : FirstRow) {
			System.out.println(i.getText());
		}
		
		//Print the table data in the second Column
		List<WebElement> SecondColumn = driver.findElements(By.xpath("//table[@id='table1']/tbody/tr/td[2]"));
		System.out.println("--Second Column--");
		for(WebElement i : SecondColumn) {
			System.out.println(i.getText());
		}
		
		//Print second Column data in the Third Row
		WebElement SecondColumnAndThirdRow = driver.findElement(By.xpath("//table[@id='table1']/tbody/tr[3]/td[2]"));
		System.out.println("--Second Column and Third Row--"+ SecondColumnAndThirdRow.getText());
		
		*/
		
		//All data in the table
		
		List<WebElement> NumberOfRows = driver.findElements(By.xpath("//table[@id='table1']//tr"));
		List<WebElement> NumberOfColumns = driver.findElements(By.xpath("//table[@id='table1']//th"));
		System.out.println(NumberOfRows.size());
		System.out.println(NumberOfColumns.size());
		for(int r=1;r<=NumberOfRows.size();r++) {
			
			if(r==1) {
				
				for(int c=1;c<=NumberOfColumns.size();c++) {
					
					String ff = "//table[@id='table1']//th["+c+"]";
					WebElement Fisrt = driver.findElement(By.xpath(ff));
					System.out.println(Fisrt.getText());
				}
				
				
			}else {
				
				for(int c=1;c<=NumberOfColumns.size();c++) {
					
					String gg = "//table[@id='table1']//tr["+(r-1)+"]/td["+c+"]";
					WebElement rem = driver.findElement(By.xpath(gg));
					System.out.println(rem.getText());
				}
				
			}
			
		}
		
		driver.quit();
		
	}

}
