package com.seleniumtest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.manager.SeleniumManager;

public class SeleniumManagerTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// from selenium 4.6.0 we don't need to use WebDriverManager, selenium will handle the driver.exe path internally
		// to avoid illegalStateException
		//SeleniumManager.getInstance().getDriverPath(null, false);
		WebDriver driver = new ChromeDriver();
	}

}
