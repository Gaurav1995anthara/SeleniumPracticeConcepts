package seleniumNewLearningGV;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DynamicWebTable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://cosmocode.io/automation-practice-webtable/");
		
		int rowsize = driver.findElements(By.xpath("//*[@id='countries']//tr")).size();
		System.out.println("rowsize--" + rowsize);
		int columnsize = driver.findElements(By.xpath("//*[@id='countries']//tr[1]//td")).size();
		System.out.println("columnsize--" + columnsize);
		
		
		for(int i=2; i<=rowsize; i++) {
			
			for(int j=1; j<=columnsize; j++) {
				
			
				String value = driver.findElement(By.xpath("//*[@id='countries']//tr["+i+"]//td["+j+"]")).getText();
				
				System.out.println(i + "---" + j + "----" + value);
				if(value.equalsIgnoreCase("Bahamian Dollar")) {
					System.out.println("eneter");
					driver.findElement(By.xpath("//*[@id='countries']//tr["+i+"]//td[1]//input[@class='hasVisited']")).click();
					break;
				}
			}
		}
		
		
	}

}
