package sameer;

import org.openqa.selenium.WebDriver;

public class HomePage {
	
	WebDriver driver;

	public HomePage(WebDriver driver) {
		System.out.println("a8");
		System.out.println(driver);
		this.driver = driver;
		System.out.println(this.driver);
		System.out.println("a9");
	}
}
