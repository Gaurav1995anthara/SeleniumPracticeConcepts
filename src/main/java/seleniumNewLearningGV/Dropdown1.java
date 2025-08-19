package seleniumNewLearningGV;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Dropdown1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://admirhodzic.github.io/multiselect-dropdown/demo.html");
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Thread.sleep(2000);
		
		/*
		driver.findElement(By.xpath("(//*[@id='field1']//following-sibling::div[@class='multiselect-dropdown'])[1]")).click();
		Thread.sleep(2000);
		List<WebElement> op1 = driver.findElements(By.xpath("(//*[@class='col ']//select[@id='field1']//following-sibling::div[@class='multiselect-dropdown']//div[@class='multiselect-dropdown-list-wrapper']//div[@class='multiselect-dropdown-list'])[1]//div"));
		
		for(WebElement i : op1) {
			System.out.println(i.getText());
			if(i.getAttribute("class").equalsIgnoreCase("checked")) {
				i.click();
			}
		}
		
		List<WebElement> op2 = driver.findElements(By.xpath("(//*[@class='col ']//select[@id='field1']//following-sibling::div[@class='multiselect-dropdown']//div[@class='multiselect-dropdown-list-wrapper']//div[@class='multiselect-dropdown-list'])[1]//div"));
		
		
		for(WebElement j : op2) {
			
			if(j.getText().equalsIgnoreCase("Lexus") || j.getText().equalsIgnoreCase("Tesla")) {
				j.click();
			}
		}
		
		Thread.sleep(2000);
		
		//driver.findElement(By.xpath("(//*[@class='container']//div[@class='multiselect-dropdown'])[1]")).click();
		*/
		driver.findElement(By.xpath("//*[@id='field2']//following-sibling::div[@class='multiselect-dropdown']")).click();
		
		WebElement searchtag = driver.findElement(By.xpath("//*[@id='field2']//following-sibling::div[@class='multiselect-dropdown']//input[@class='multiselect-dropdown-search form-control']"));
//		searchtag.click();
//		searchtag.sendKeys("ch");
		
		List<WebElement> alls = driver.findElements(By.xpath("//*[@id='field2']//following-sibling::div[@class='multiselect-dropdown']//div[@class='multiselect-dropdown-list']//div//label"));
		
		ArrayList<String> source = new ArrayList<String>();
		
		for(WebElement i : alls) {
			if(!i.getText().equals("All")) {
			source.add(i.getText());
			System.out.println(i.getText());
			}
		}
		
		ArrayList<String> target = new ArrayList<String>(source);
		Collections.sort(target);
		System.out.println("----------------");
		for(String j : target) {
			
			System.out.println(j);
		}
		
		boolean result = source.equals(target);
		System.out.println(result);
		
		/*
		searchtag.click();
		searchtag.sendKeys("ch");
		for(WebElement j : alls) {
			System.out.println(j.getText());
			if(j.getText().contains("Ch")) {
				j.click();
			}
		}
		*/
	}

}
