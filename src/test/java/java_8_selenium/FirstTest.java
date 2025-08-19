package java_8_selenium;

import java.util.List;
import java.util.function.Consumer;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FirstTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		
		List<WebElement> elements = driver.findElements(By.xpath("//a"));
		/*
		elements.forEach((e)->{
			if(!e.getText().isBlank())
				System.out.println(e.getText());
		});
		*/
		
		
		
		
		long ans = elements.stream().map(e -> e.getText()).filter(e -> !e.isBlank()).peek(e -> System.out.println(e)).count();
		
		System.out.println("count : " + ans);
		
		driver.quit();
		
		
	}

	
}
