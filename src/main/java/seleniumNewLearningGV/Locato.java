package seleniumNewLearningGV;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locato {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver= new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		
		//driver.findElement(By.xpath("//input[@class='Pke_EE']")).sendKeys("mobile");
		driver.findElement(By.id("idvalue"));	
		driver.findElement(By.name("name value"));
		
		// should be "a" tag with "href" attribute then only we can use linkText and partialLinkText
		// <a href="sdddf">My Profile</a>
		driver.findElement(By.linkText("My Profile")).click();
		driver.findElement(By.partialLinkText("somethingpartial"));
		
		// normally we use when we want to fetch more than 1 elements
		driver.findElement(By.className("classnamevalue"));
		driver.findElement(By.tagName("tagname"));
		
		
		// css selector
		//id
		driver.findElement(By.cssSelector("tagname#idvalue")).sendKeys("something");
		//or  tagname is optional
		driver.findElement(By.cssSelector("#idvalue")).sendKeys("something");
		
		
		//class
		driver.findElement(By.cssSelector("tagname.classname")).sendKeys("something");
		//or
		driver.findElement(By.cssSelector(".classname")).sendKeys("something");
		
		
		
		//tag with attribute
		driver.findElement(By.cssSelector("input[attribute='value']"));
		//or
		driver.findElement(By.cssSelector("[attribute='value']"));
		
		
		//tag class attribute
		
		driver.findElement(By.cssSelector("input.classname[attribute='value']"));
		//or
		driver.findElement(By.cssSelector(".classname[attribute='value']"));
		
		
		//starts with "^"
		driver.findElement(By.cssSelector("input[attribute^='val']"));
		//example 
		driver.findElement(By.cssSelector("input[name^='em']"));
		
		
		//ends with "$"
		driver.findElement(By.cssSelector("input[attribute$='lue']"));
		//example
		driver.findElement(By.cssSelector("input[name$='ail']"));
		
		
		//contains "*"
		driver.findElement(By.cssSelector("input[attribute*='lue']"));
		//example
		driver.findElement(By.cssSelector("input[class*='control']"));
		
		
	//------------------------------------------------------------------------
	//xpath
		
		driver.findElement(By.xpath("//inputtag[@attribute='value']")).sendKeys("hello");
		
		driver.findElement(By.xpath("//inputTag[@attribute='value' and @attribute='value']")).sendKeys("hello");
		
		driver.findElement(By.xpath("//inputTag[@attribute='value' or @attribute='value']")).click();
		
		driver.findElement(By.xpath("//inputTag(text()='makbook')")).click();
		
		driver.findElement(By.xpath("//inputTag[contains(@attribute,'value')]")).sendKeys("hello");
		
		driver.findElement(By.xpath("//inputTag[starts-with(@attribute,'value')]")).sendKeys("hello");
		
		driver.findElement(By.xpath("//inputType[@attribute='value']/parent::inputType[@attribute='value']"));
		
		driver.findElement(By.xpath("//inputType[@attribute='value']/child::inputType[@attribute='value']"));
		//or
		driver.findElement(By.xpath("//inputType[@attribute='value']/inputType[@attribute='value']"));
		
		driver.findElement(By.xpath("//inputType[@attribute='value']/ancestor::inputType[@attribute='value']")); //parent of parent
		
		driver.findElement(By.xpath("//inputType[@attribute='value']/descendant::inputType[@attribute='value']")); // child of child
		//or
		driver.findElement(By.xpath("//inputType[@attribute='value']//inputType[@attribute='value']"));
		
		// these are following siblings
		driver.findElement(By.xpath("//inputType[@attribute='value']/following-sibling::inputType[@attribute='value']"));
		
		// these are preceding siblings
		driver.findElement(By.xpath("//inputType[@attribute='value']/preceding-sibling::inputType[@attribute='value']"));
		
		// just preceding can be parent or grand parent (something above the self) 
		driver.findElement(By.xpath("//inputType[@attribute='value']/preceding::inputType[@attribute='value']"));
		
		// just following can be child or sibling or grand child (something below the self) 
		driver.findElement(By.xpath("//inputType[@attribute='value']/following::inputType[@attribute='value']"));
		
	}

}
