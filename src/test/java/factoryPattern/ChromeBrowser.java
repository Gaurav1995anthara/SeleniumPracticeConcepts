package factoryPattern;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ChromeBrowser implements BrowseDriver{

	@Override
	public WebDriver createDriver() {
		return new ChromeDriver();
	}

}
