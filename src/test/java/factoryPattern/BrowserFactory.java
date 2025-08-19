package factoryPattern;

public class BrowserFactory {

	public static BrowseDriver factory(String browser) {
		
		switch (browser) {
		case "chrome":
			return new ChromeBrowser();
		case "firefox":
			return new FirefoxBrowser();	
		default:
			break;
		}
		return null;
	}
}
