package july2025;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class Locatorss {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("");
		
		WebElement passwd = driver.findElement(By.xpath("//div[contains(@id,'gv_')]"));
		
		WebElement uname = driver.findElement(By.xpath("//div[starts-with(@id, 'gv')]"));
		
		driver.findElement(By.xpath("//div[text()='gv']"));
		
		// selenium 4
		
		driver.findElement(RelativeLocator.with(By.tagName("input")).above(passwd));
		driver.findElement(RelativeLocator.with(By.tagName("input")).below(passwd));
		driver.findElement(RelativeLocator.with(By.tagName("input")).toLeftOf(passwd));
		driver.findElement(RelativeLocator.with(By.id("")).near(passwd));
		driver.findElement(RelativeLocator.with(By.id("")).toRightOf(passwd));
	}

}
