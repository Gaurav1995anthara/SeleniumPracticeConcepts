package AugSelenium;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Windows {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().window().minimize();
		
		Dimension di = driver.manage().window().getSize();
		System.out.println(di);
		
		Point p = driver.manage().window().getPosition();
		System.out.println(p);
		
		Dimension dim = new Dimension(100,200);
		driver.manage().window().setSize(dim);
		
		Point po = new Point(40,50);
		driver.manage().window().setPosition(po);
		
	}

}
