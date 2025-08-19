package july2025;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdown1 {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.get("https://admirhodzic.github.io/multiselect-dropdown/demo.html");
		driver.manage().window().maximize();
/*
		driver.findElement(By.xpath("//div[@id='demo_groups-dropdown']")).click();

		WebElement ele = driver.findElement(By.id("demo_groups"));

		Select s = new Select(ele);

		List<WebElement> list = s.getOptions();

		for (WebElement i : list) {
			System.out.println(i.getText());

			if (i.getText().equalsIgnoreCase("Three")) {
				i.click();
				break;
			}

		}

		Thread.sleep(3000);
		
*/		
		
/*		
		List<WebElement> all = driver.findElements(By.xpath("//div[@id='demo_multiple-dropdown']/child::div/child::div[@class='fs-scrollbar-content']/button"));
		
		for(WebElement j : all) {
			
			System.out.println(j.getText());
			
			if(j.getText().equalsIgnoreCase("Nine")) {
				j.click();
				break;
			}
		}
		
		Thread.sleep(3000);
*/
	
/*		
		driver.findElement(By.className("multiselect-dropdown")).click();
		List<WebElement> ak = driver.findElements(By.xpath("(//div[@class='multiselect-dropdown']/child::div/child::div)[1]/div"));
		
		for(WebElement i : ak) {
		 if(i.getAttribute("class").equalsIgnoreCase("checked")) {
			 i.click();
		 }else if(i.getText().equalsIgnoreCase("Volvo")) {
			 i.click();
		 }
		}
		
		Thread.sleep(3000);
		
*/		
		Thread.sleep(5000);
		driver.findElement(By.xpath("/html/body/div/div/div/div[2]")).click();
		driver.findElement(By.className("multiselect-dropdown")).click();
		List<WebElement> ajp = driver.findElements(By.xpath("(//div[@class='multiselect-dropdown']/child::div/child::div)[2]/div/label"));
		
		for(WebElement h : ajp) {
			
			System.out.println(h.getText());
		}
		Thread.sleep(3000);
	}

}
