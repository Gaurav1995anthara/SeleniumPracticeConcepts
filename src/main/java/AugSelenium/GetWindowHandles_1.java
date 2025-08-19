package AugSelenium;

import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetWindowHandles_1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com");
		String parent = driver.getWindowHandle();
		
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.facebook.com");
		
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.amazon.com");
		
		driver.switchTo().newWindow(WindowType.WINDOW);
		driver.get("https://www.myntra.in");
		
		driver.switchTo().newWindow(WindowType.WINDOW);
		driver.get("https://www.cnn.com");
		
		Set<String> handles = driver.getWindowHandles();
		
		for(String i : handles) {
			if(driver.switchTo().window(i).getTitle().equalsIgnoreCase("Facebook – log in or sign up")) {
				System.out.println("In my page" + driver.getCurrentUrl());
				break;
			}
		}
		
		for(String i : handles) {
			if(!driver.switchTo().window(i).getTitle().equalsIgnoreCase("Facebook – log in or sign up")) {
				driver.close();
			}
		}
		
	}

}
