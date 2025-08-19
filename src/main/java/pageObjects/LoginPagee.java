package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import testBase.DriverFactory;
import testBase.TestBase;

public class LoginPagee extends TestBase{

	
	  public WebDriver driver;

	public LoginPagee(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
	
	@FindBy(id="email") 
	WebElement Email;
	
	@FindBy(id="pass") 
	WebElement Password;
	
	public void loginnn() {
		Email.sendKeys("gaurav");
		Password.sendKeys("hello");
	}
	
	
	
	/*
	
	By EMAIL = By.id("email");
	By PASSWORD = By.id("pass");


	public void loginnn() {
		// TODO Auto-generated method stub
		DriverFactory.getInstance().getDriver().findElement(EMAIL).sendKeys("gaurav");
		DriverFactory.getInstance().getDriver().findElement(PASSWORD).sendKeys("gaurav");
	}
	*/
}
