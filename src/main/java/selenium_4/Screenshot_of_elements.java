package selenium_4;

import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class Screenshot_of_elements {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		
		driver.manage().window().maximize();
		
		WebElement email = driver.findElement(RelativeLocator.with(By.id("email")));
		File src = email.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(src, new File(".//foldername/filename.png"));
		
	
		// works only for Firefox driver (to take full page screenshot)
		File fullPageScreenshot = ((FirefoxDriver) driver).getFullPageScreenshotAs(OutputType.FILE);
		System.out.println("Full page screenshot saved at: " + fullPageScreenshot.getAbsolutePath());
		driver.quit();
		
		
	}

}
