package seleniumNewLearningGV;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TEsting {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
	//	Thread.sleep(15000);
	//	driver.findElement(By.xpath("//*[@class='_38VF5e']//div[@class='H6-NpN _3N4_BX']//a[@title='Login']")).click();
		driver.findElement(By.cssSelector("._38VF5e .H6-NpN img[class='-dOa_b XdYXbi']")).click();
		driver.findElement(By.cssSelector("div._38VF5e div[class='_1Us3XD'] ul[class = '_3YjYK7 ecs1XG'] a:nth-child(2).yx2hEq")).click();
		
		
	}

}
