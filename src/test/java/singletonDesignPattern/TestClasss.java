package singletonDesignPattern;

import org.openqa.selenium.By;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestClasss {

	@BeforeMethod
	public void start() {
		CreateDriver.getInstance().setDriver();
		CreateDriver.getInstance().getDriver().get("https://www.google.com");
	}
	
	
	@Test
	public void test1() {
		
		CreateDriver.getInstance().getDriver().getTitle();
	}
	
	
	@Test
	public void test2() {
		
		CreateDriver.getInstance().getDriver().getTitle();
	}
	
	@Test
	public void test3() {
		
		CreateDriver.getInstance().getDriver().getTitle();
	}
	
	@AfterMethod
	public void end() {
		CreateDriver.getInstance().getDriver().quit();
	}
}
