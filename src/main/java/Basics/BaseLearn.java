package Basics;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class BaseLearn {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		String title = driver.getTitle();
		System.out.println(title);
		String url = driver.getCurrentUrl();
		System.out.println(url);
		//implicitlyWait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		//driver.close();
		driver.findElement(By.id("twotabsearchtextbox")).click();
		
		//xpath
		//input[@id='twotabsearchtextbox']
		
		//contains
		//input[contains(@id,'twotabsearchtextbox')]
		
		//and , or
		//input[@id='twotabsearchtextbox' or @class='nav-input nav-progressive-attribute']
		//input[@id='twotabsearchtextbox' and @class='nav-input nav-progressive-attribute']
		
		//starts-with
		//input[starts-with(@name,'pass')]
		
		//text
		//button[text()='Free Sign Up']
		
		
//-------------------------------------------------
		
		//css with child
		
		driver.findElement(By.cssSelector("input[id='twotabsearchtextbox']:nth-child(2)"));
		
		
		
		
		driver.switchTo().frame(0);
		driver.switchTo().parentFrame();
		driver.switchTo().defaultContent();
		
		
		
		for(int i=0;i<=framessize;i++) {
			
			driver.switchTo().frame(i);
			int size = driver.findElements(By.xpath("")).size();
			if(size>0) {
				frameindex = i;
				break;
			}
			
			driver.switchTo().defaultContent();
			
			Actions a  = new Actions(driver);
			
			
			driver.navigate();
			driver.getWindowHandle();
		}
		
		
		
		
		int frames = driver.findElements(By.linkText("iframe")).size();
		for(int i=0;i<frames;i++) {
		driver.switchTo().frame(i);
		int size = driver.findElements(By.xpath("")).size();
		if(size>0) {
		 int frameid = i;
		 break;
		}
		
		driver.switchTo().defaultContent();
		
		}
		
		
		Alert alert = driver.switchTo().alert();
		alert.accept();
		alert.dismiss();
		alert.getText();
		alert.sendKeys("gaurav");
	
		
	}

	
	
}
