package com.seleniumtest;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

public class Testingh {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.navigate().to("");
		
	     Actions action = new Actions(driver);
		
		// TODO Auto-generated method stub
/*
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com");
		Thread.sleep(3000);
		
		driver.switchTo().newWindow(WindowType.WINDOW);
		driver.get("https://www.facebook.com");
		Thread.sleep(3000);
		
		Set<String> ans = driver.getWindowHandles();
		System.out.println(ans.size());
		for(String i : ans) {
			
			String title =driver.switchTo().window(i).getTitle();
			System.out.println(title);
			Thread.sleep(2000);
			if(title.contains("Facebook – log in or sign up")) {
				
				System.out.println("====" + driver.getTitle());
				driver.switchTo().newWindow(WindowType.TAB);
				System.out.println("====1111" + driver.getTitle());
				driver.get("https://www.flipkart.com");
				System.out.println(driver.getTitle());
				Thread.sleep(3000);
			}
		}
		
	*/
		
		
		//---------------------------------------------------------------------------------------
		// open new tab using javascript executor
		
		
		/*
		
		WebDriver driver = new ChromeDriver();
        driver.get("https://www.google.com");
        Thread.sleep(3000);

        // Open a new window and navigate to Facebook
        driver.switchTo().newWindow(WindowType.WINDOW);
        driver.get("https://www.facebook.com");
        Thread.sleep(3000);

        // Capture the Facebook window handle
        String facebookWindowHandle = driver.getWindowHandle();

        // Switch to Facebook window and create a new tab using JavaScript
        driver.switchTo().window(facebookWindowHandle);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.open('about:blank', '_blank');"); // Create a new blank tab 
        Thread.sleep(2000);

        // Switch to the newly created tab
        Set<String> windowHandles = driver.getWindowHandles();
        for (String handle : windowHandles) {
            driver.switchTo().window(handle);
            if (driver.getTitle().isEmpty()) { // Identify the blank tab
                driver.get("https://www.flipkart.com"); // Open Flipkart in the new tab
                break;
            }
        }

*/
		
		WebDriver driver = new ChromeDriver();
        driver.get("https://www.google.com");
        Thread.sleep(3000);

        // Open a new window and navigate to Facebook
        driver.switchTo().newWindow(WindowType.WINDOW);
        driver.get("https://www.facebook.com");
        Thread.sleep(3000);

        // Capture the Facebook window handle
        String facebookWindowHandle = driver.getWindowHandle();

        // Switch to Facebook window and create a new tab using JavaScript
        driver.switchTo().window(facebookWindowHandle);
        
        
        Actions a = new Actions(driver);
        a.keyDown(Keys.CONTROL).sendKeys("t").keyUp(Keys.CONTROL).perform();
        Thread.sleep(2000);
		// Quit the browser
	//	driver.quit();
		
		

	}

}
