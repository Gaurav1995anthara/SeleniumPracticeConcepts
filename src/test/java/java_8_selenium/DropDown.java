package java_8_selenium;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DropDown {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com/automation-practice-form");
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Thread.sleep(5000);
		driver.findElement(By.xpath("//*[@id=\"state\"]/div[1]/div[1]/div[1]")).click();
		
		List<WebElement> all = driver.findElements(By.xpath("//div[@class=' css-26l3qy-menu']//div//div"));
		
		for(WebElement a : all) {
			System.out.println(a.getText());
		}
		System.out.println("---------------------------");
		all.stream().map(e -> e.getText()).forEach(e -> System.out.println(e));
		
		System.out.println("---------------------------");
		all.stream().map(e -> e.getText()).filter(e -> e.startsWith("H")).forEach(e -> System.out.println(e));
		
		System.out.println("---------------------------");
		all.stream().map(e -> e.getText()).filter(e -> !e.equalsIgnoreCase("Uttar Pradesh")).forEach(e -> System.out.println(e));
		
		
		System.out.println("---------------------------");
		
		boolean isSorted = all.stream().map(e -> e.getText()).collect(Collectors.toList())
		.stream().sorted().collect(Collectors.toList())
		.equals(all.stream().map(e -> e.getText()).collect(Collectors.toList()));
		
		if(isSorted) {
			System.out.println("sorteed");
		}else {
			System.out.println("not");
		}
		
		
		driver.quit();
		
	}

}
