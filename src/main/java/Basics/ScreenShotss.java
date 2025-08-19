package Basics;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScreenShotss {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		
		String ans = driver.findElement(By.xpath("")).getText();
		
	//	TakesScreenshot ts = (TakesScreenshot)driver;
	//	File source = ts.getScreenshotAs(OutputType.FILE);
	//	File target = new File(".//requiredFolderPath");
	//	FileUtils.copyFile(source, target);
		
		File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(src, new File(".//requiredpath"));
		
	}

}
