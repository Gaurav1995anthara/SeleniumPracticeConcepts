package seleniumNewLearningGV;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class GetWindowHandless {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		String Mainwindow = driver.getWindowHandle();
		
		WebElement source = driver.findElement(By.xpath("//*[@alt='Dropdown with more help links']"));
		List<WebElement> lists = driver.findElements(By.xpath("//*[@class='_3YjYK7']//a//li//div//img[@class='SFnind']"));
		
		
		Actions a = new Actions(driver);
		a.moveToElement(source).build().perform();
		
		for(WebElement i: lists) {		
			a.keyDown(Keys.CONTROL).click(i).keyUp(Keys.CONTROL).build().perform();
			//Thread.sleep(2000);			
		}
		
		Set<String> allwindows = driver.getWindowHandles();
		ArrayList<String> as = new ArrayList<String>(allwindows);
		
		for(String k : allwindows) {
			
			System.out.println(driver.switchTo().window(k).getTitle() + "-----" + k);
			
		}
		

		System.out.println(driver.switchTo().window(as.get(3)).getTitle());
		Thread.sleep(3000);
			
		
		
		for(String j : allwindows) {
			
			if(driver.switchTo().window(j).getTitle().equalsIgnoreCase("Flipkart Ads Platform")) {
				
				driver.findElement(By.xpath("//*[@placeholder='Enter email']")).sendKeys("gaurav");
				driver.findElement(By.xpath("//*[@placeholder='Enter password']")).sendKeys("hello");
						
			}
		}
		
		for(String g : allwindows) {
			
			if(!g.equals(Mainwindow)) {
				driver.switchTo().window(g).close();
			}
		}
		driver.switchTo().window(Mainwindow);
		driver.findElement(By.xpath("//*[@placeholder='Search for Products, Brands and More']")).sendKeys("iphone");
		Thread.sleep(2000);
		
		List<WebElement> alldisplay =  driver.findElements(By.xpath("//*[@class='_1sFryS _2x2Mmc _3ofZy1']//li//div//a//div[@class='YGcVZO _2VHNef']"));
		
		for(WebElement z : alldisplay) {
			System.out.println(z.getText());
			if(z.getText().contains("iphone 16 pro")) {
				z.click();
			}
		}
	}

}
