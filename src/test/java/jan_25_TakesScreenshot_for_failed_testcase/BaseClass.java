package jan_25_TakesScreenshot_for_failed_testcase;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseClass {

	static WebDriver driver;

	public static void setup() {

		driver = new ChromeDriver();
		driver.get("https://www.google.com");
	}

	public static void captureScreenshot(String result) throws IOException {

		TakesScreenshot ts = (TakesScreenshot) driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(src, new File(".//Screenshots/"+result+".png"));

		//System.getProperty("user.dir") + "/Screenshots/" + result + ".png"
	}

	public static void tearDown() {
		driver.quit();
	}
}
