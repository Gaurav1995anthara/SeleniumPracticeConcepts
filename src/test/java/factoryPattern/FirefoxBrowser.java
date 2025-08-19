package factoryPattern;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class FirefoxBrowser implements BrowseDriver{

	@Override
	public WebDriver createDriver() {
		// TODO Auto-generated method stub
		return new FirefoxDriver();
	}

	
}
