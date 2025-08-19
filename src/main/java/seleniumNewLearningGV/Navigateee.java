package seleniumNewLearningGV;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Navigateee {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
	//	driver.navigate().to("https://www.facebook.com");
	//	driver.navigate().to("https://www.amazon.in");
		
		driver.get("https://www.facebook.com");
		driver.get("https://www.amazon.in");
		
		driver.navigate().back();
		driver.navigate().forward();
		
		
	}

}
