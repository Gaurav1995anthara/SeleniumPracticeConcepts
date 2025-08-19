package selenium_4;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class Switch_to_new_Window_or_Tab {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.google.com");
		String gtitle = driver.getTitle();
		driver.findElement(By.name("q")).sendKeys("gaurav");
		
		driver.switchTo().newWindow(WindowType.WINDOW);
		driver.get("https://www.flipkart.com");
		
		System.out.println(driver.getWindowHandles().size());
		
		Set<String> win = driver.getWindowHandles();
		
		for(String i : win) {
			
			String pageTile = driver.switchTo().window(i).getTitle();
			
			if(!pageTile.equalsIgnoreCase(gtitle)) {
				driver.close();
			}
			
		}
	}

}
