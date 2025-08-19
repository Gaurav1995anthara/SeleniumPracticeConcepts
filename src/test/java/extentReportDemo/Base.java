package extentReportDemo;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Base {

	public static WebDriver driver;
	
	public void initialize() {
		
		driver = new ChromeDriver();
		driver.get("https://www.google.com");
	}
	
	
	public static String captureScreenshotp1(String result) throws IOException {
		
		TakesScreenshot takesscreenshot = (TakesScreenshot) driver;
		File source = takesscreenshot.getScreenshotAs(OutputType.FILE);
		File target = new File (System.getProperty("user.dir") + "/Screenshots/"+result+".png");
		FileUtils.copyFile(source, target);
		return System.getProperty("user.dir") + "/Screenshots/"+result+".png";
	
	}
	
	
	public static void closedriver() {
	
		driver.quit();
	}
	
}
