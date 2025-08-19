package pageFactory;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class NonPageFactory {

	WebDriver driver;

	private By username = By.id("uname");
	private By password = By.className("passwd");

	public NonPageFactory(WebDriver driver) {
		this.driver = driver;

	}

	public void cred(String pgusername, String pgpasswd) {

		driver.findElement(username).sendKeys(pgusername);
		driver.findElement(password).sendKeys(pgpasswd);
	}
}
