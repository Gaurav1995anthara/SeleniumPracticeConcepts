package seleniumNewLearningGV;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ALL_Actions {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Thread.sleep(2000);
		
		
		WebElement source = driver.findElement(By.id("nav-link-accountList-nav-line-1"));
		List<WebElement> lists = driver.findElements(By.xpath("//*[@id='nav-al-wishlist']//a[@class='nav-link nav-item']//span"));
		
		Actions a = new Actions(driver);
		a.moveToElement(source).perform();
		
		for(WebElement  i : lists) {
			
			a.moveToElement(source).keyDown(Keys.CONTROL).click(i).keyUp(Keys.CONTROL).build().perform();
		}
	}

}
