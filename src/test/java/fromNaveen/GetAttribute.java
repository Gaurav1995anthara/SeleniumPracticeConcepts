package fromNaveen;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetAttribute {

	static WebDriver driver;
	
	public static void main(String[] args) {
		
		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		
		WebElement firstName = driver.findElement(By.id("input-firstname"));
		

		String placeholderVal1 = firstName.getDomAttribute("placeholder");
		System.out.println(placeholderVal1);
		
		String classs = firstName.getDomAttribute("class");
		System.out.println(classs);
		
		firstName.sendKeys("gaurav varma A");
		
		String tagName = firstName.getDomProperty("tagName");
		System.out.println(tagName);
		
		String value = firstName.getDomProperty("value");
		System.out.println(value);
		
		String tgname = firstName.getTagName();
		System.out.println(tgname);
	}

}
