package pageFactory;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PageFac {

	WebDriver driver;
	
	
	@FindBy(id = "uname")
	private WebElement username;
	
	@FindBy(id = "pass")
	private WebElement password;
	
	public PageFac(WebDriver driver){
		
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void cred(String pgusername ,String pgpasswd) {
		
		username.sendKeys(pgusername);
		password.sendKeys(pgpasswd);
	}
}
