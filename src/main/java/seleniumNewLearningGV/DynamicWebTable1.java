package seleniumNewLearningGV;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DynamicWebTable1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://practice.expandtesting.com/dynamic-table");
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		int row = driver.findElements(By.xpath("//*[@class='table table-striped']//tbody//tr")).size();
		
		int col = driver.findElements(By.xpath("//*[@class='table table-striped']//tbody//tr[1]//td")).size();
		String cpuload;
		for(int i=1;i<=row;i++) {
			
			String name = driver.findElement(By.xpath("//*[@class='table table-striped']//tbody//tr["+i+"]//td[1]")).getText();
			
			if(name.equalsIgnoreCase("Chrome")) {
				
				for(int j=2;j<=col;j++) {
					String ans = driver.findElement(By.xpath("//*[@class='table table-striped']//tbody//tr["+i+"]//td["+j+"]")).getText();
					if(ans.contains("%")) {
						cpuload = ans;
						System.out.println(cpuload);
					}
				}
			}
		}
		
		
		
		
		
		
		
		
		
		
		
	}

}
