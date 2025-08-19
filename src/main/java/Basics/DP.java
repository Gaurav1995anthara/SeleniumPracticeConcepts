package Basics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DP {

	
	@Test(dataProvider="provider")
	public void setup(String username, String password) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com");
		System.out.println(username);
		System.out.println(password);
		
	}

	
	@DataProvider
	public Object[][] provider() {
		
		Object[][] obj = {{"gv1","gv123"},{"gv2","gv456"},{"gv3","gv890"}};
		return obj;
	}
}
