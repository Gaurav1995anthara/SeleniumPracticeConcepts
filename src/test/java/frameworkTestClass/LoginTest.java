package frameworkTestClass;

import org.testng.annotations.Test;

import pageObjects.LoginPagee;
import testBase.DriverFactory;
import testBase.TestBase;

public class LoginTest extends TestBase{
	
	LoginPagee login = new LoginPagee(DriverFactory.getInstance().getDriver());
	
	
	@Test
	public void testOne() {
		System.out.println("1");
		login.loginnn();
	}
	
	@Test
	public void testTwo() {
		System.out.println("2");
		login.loginnn();
	}
	
	@Test
	public void testThree() {
		System.out.println("3");
		login.loginnn();
	}
	
	@Test
	public void testFour() {
		System.out.println("4");
		login.loginnn();
	}

}
