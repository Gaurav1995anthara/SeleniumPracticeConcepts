package AugSelenium;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetWindowHandlessss {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		String parent = driver.getWindowHandle();
		
		driver.findElement(By.xpath("//a[text()='OrangeHRM, Inc']")).click();
		driver.findElement(By.xpath("//a[@target='_blank'][1]")).click();
		driver.findElement(By.xpath("//a[@target='_blank'][2]")).click();
		driver.findElement(By.xpath("//a[@target='_blank'][3]")).click();
		driver.findElement(By.xpath("//a[@target='_blank'][4]")).click();
		
		Set<String> handles = driver.getWindowHandles();
		
		for(String i : handles) {
			
			if(driver.switchTo().window(i).getTitle().equalsIgnoreCase("Twitter")) {
				break;
			}
		}
		
		Thread.sleep(5000);
		
		for(String j : handles) {
			
			if(!j.equals(parent)) {
				driver.switchTo().window(j).close();
			
			}
		}
		
	}

}
