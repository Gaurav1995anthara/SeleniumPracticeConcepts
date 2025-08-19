package seleniumNewLearningGV;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DropDownn {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
/*
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.cleartrip.com/flights?utm_source=google_fl_search_ad&utm_medium=cpc&utm_campaign=Gen:High-Conv_Exact-DeskTab&utm_content=Customizer_ad&dxid=CjwKCAjw9p24BhB_EiwA8ID5Bi9jSWLly-NyJ8UEuWyATSyOkea6z5EwDeIvWR11i5gztrqrqNSU_hoCjWoQAvD_BwE&gad_source=1&gclid=CjwKCAjw9p24BhB_EiwA8ID5Bi9jSWLly-NyJ8UEuWyATSyOkea6z5EwDeIvWR11i5gztrqrqNSU_hoCjWoQAvD_BwE");
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.findElement(By.xpath("//*[@class=' c-pointer c-neutral-900']")).click();
		
		driver.findElement(By.xpath("//*[@class='fw-500 fs-4 ml-2']//following-sibling::span[@class='ml-1 flex']")).click();
		
		List<WebElement> ele =driver.findElements(By.xpath("//*[@class='bg-neutral-100 br-12 p-absolute z-50 w-100p l-0 t-48 py-2']//li//div//p"));
		
		for(WebElement i : ele) {
			if(i.getText().equalsIgnoreCase("Round trip")) {
				i.click();
			}
		}
		
		driver.findElement(By.xpath("//*[@class='field-1 h-13 flex flex-middle p-relative pr-4 w-100p ']//div//following-sibling::input[@placeholder='Where from?']")).click();
		
	//	List<WebElement> from = driver.findElements(By.xpath("//*[@class='dropdown p-absolute t-13 ln-1 w-100p']//ul//li//div//div[@class='mr-4']//p"));
		  WebDriverWait waits = new WebDriverWait(driver, Duration.ofSeconds(10));
		  for (int attempts = 0; attempts < 3; attempts++) {
		  try{
		List<WebElement> from = waits.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//*[@class='dropdown p-absolute t-13 ln-1 w-100p']//ul//li//div//div[@class='mr-4']//p")));
		for(WebElement i : from) {
			
			if(i.getText().equalsIgnoreCase("Hyderabad, IN - Rajiv Gandhi International (HYD)")) {
				i.click();
			}
		}
		}catch (StaleElementReferenceException e) {
	                // Log the exception and retry
	                System.out.println("Stale element reference, retrying...");
	            }
		  }
		  
		  
		  driver.findElement(By.xpath("//*[@class='fw-500 fs-16 ml-2']//following-sibling::span")).click();
		  
		 List<WebElement> no =  driver.findElements(By.xpath("//*[@class='sc-aXZVg bZgzcV w-100p px-3 pt-3 pb-6']//div[@class='sc-aXZVg gEqYdu']//div//div[@class='sc-aXZVg bGOoDZ flex flex-column']//p[@class='sc-dcJsrY jxPYJU lh-solid c-inherit-imp']"));
		
		 WebElement adults = driver.findElement(By.xpath("(//*[@class='sc-aXZVg bZgzcV w-100p px-3 pt-3 pb-6']//div[@class='sc-aXZVg gEqYdu']//div//div[@class='flex flex-1 flex-middle flex-end']//button[@class='bn c-pointer'])[1]"));
		 
		 WebElement childrens = driver.findElement(By.xpath("(//*[@class='sc-aXZVg bZgzcV w-100p px-3 pt-3 pb-6']//div[@class='sc-aXZVg gEqYdu']//div//div[@class='flex flex-1 flex-middle flex-end']//button[@class='bn c-pointer'])[2]"));
		 
		 WebElement Infant = driver.findElement(By.xpath("(//*[@class='sc-aXZVg bZgzcV w-100p px-3 pt-3 pb-6']//div[@class='sc-aXZVg gEqYdu']//div//div[@class='flex flex-1 flex-middle flex-end']//button[@class='bn c-pointer'])[3]"));
		 
		 
		 for(WebElement j : no){
			 
			 if(j.getText().equalsIgnoreCase("Adults")) {
				 int n = 5;
				 for(int i=0;i<n;i++) {
					 
					 adults.click();
				 }
				 
			 }else if(j.getText().equalsIgnoreCase("Children")) {
				 
				 
				 int n = 3;
				 for(int i=0;i<n;i++) {
					 
					 childrens.click();
				 }
			 }else if(j.getText().equalsIgnoreCase("Infants")) {
				 
				 int n = 2;
				 for(int i=0;i<n;i++) {
					 
					 Infant.click();
				 }
				 
			 }
		 }
		 
		 
		 
*/		 
		 
		 
		 
		 
		 
		
		 WebDriver driver = new ChromeDriver();
	        driver.get("https://www.cleartrip.com/flights");
	        driver.manage().window().maximize();
	        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));

	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	        // Click on the 'Round trip' option
	        driver.findElement(By.xpath("//*[@class=' c-pointer c-neutral-900']")).click();
	        driver.findElement(By.xpath("//*[@class='fw-500 fs-4 ml-2']//following-sibling::span[@class='ml-1 flex']")).click();

	        List<WebElement> ele = driver.findElements(By.xpath("//*[@class='bg-neutral-100 br-12 p-absolute z-50 w-100p l-0 t-48 py-2']//li//div//p"));
	        
	        for (WebElement i : ele) {
	            if (i.getText().equalsIgnoreCase("Round trip")) {
	                i.click();
	                break; // Exit after clicking
	            }
	        }

	        // Click on the 'Where from?' input field
	        driver.findElement(By.xpath("//*[@class='field-1 h-13 flex flex-middle p-relative pr-4 w-100p ']//div//following-sibling::input[@placeholder='Where from?']")).click();

	        // Click on the dropdown option for 'Hyderabad'
	        clickElement(driver, By.xpath("//*[@class='dropdown p-absolute t-13 ln-1 w-100p']//ul//li//div//div[@class='mr-4']//p"), "Hyderabad, IN - Rajiv Gandhi International (HYD)");
	        
	        driver.findElement(By.xpath("//*[@class='fw-500 fs-16 ml-2']//following-sibling::span")).click();
			  
			 List<WebElement> no =  driver.findElements(By.xpath("//*[@class='sc-aXZVg bZgzcV w-100p px-3 pt-3 pb-6']//div[@class='sc-aXZVg gEqYdu']//div//div[@class='sc-aXZVg bGOoDZ flex flex-column']//p[@class='sc-dcJsrY jxPYJU lh-solid c-inherit-imp']"));
			
			 WebElement adults = driver.findElement(By.xpath("(//*[@class='sc-aXZVg bZgzcV w-100p px-3 pt-3 pb-6']//div[@class='sc-aXZVg gEqYdu']//div//div[@class='flex flex-1 flex-middle flex-end']//button[@class='bn c-pointer'])[1]"));
			 
			 WebElement childrens = driver.findElement(By.xpath("(//*[@class='sc-aXZVg bZgzcV w-100p px-3 pt-3 pb-6']//div[@class='sc-aXZVg gEqYdu']//div//div[@class='flex flex-1 flex-middle flex-end']//button[@class='bn c-pointer'])[2]"));
			 
			 WebElement Infant = driver.findElement(By.xpath("(//*[@class='sc-aXZVg bZgzcV w-100p px-3 pt-3 pb-6']//div[@class='sc-aXZVg gEqYdu']//div//div[@class='flex flex-1 flex-middle flex-end']//button[@class='bn c-pointer'])[3]"));
			 
			 
			 for(WebElement j : no){
				 
				 if(j.getText().equalsIgnoreCase("Adults")) {
					 int n = 5;
					 for(int i=0;i<n;i++) {
						 
						 adults.click();
					 }
					 
				 }else if(j.getText().equalsIgnoreCase("Children")) {
					 
					 
					 int n = 3;
					 for(int i=0;i<n;i++) {
						 
						 childrens.click();
					 }
				 }else if(j.getText().equalsIgnoreCase("Infants")) {
					 
					 int n = 2;
					 for(int i=0;i<n;i++) {
						 
						 Infant.click();
						 Thread.sleep(2000);
					 }
					 
				 }
			 }

	        driver.quit();
	    }

	    public static void clickElement(WebDriver driver, By locator, String expectedText) throws InterruptedException {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        for (int attempts = 0; attempts < 3; attempts++) {
	            try {
	                List<WebElement> elements = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
	                for (WebElement element : elements) {
	                    if (element.getText().equalsIgnoreCase(expectedText)) {
	                        element.click();
	                        Thread.sleep(2000);
	                        return; // Exit if successful
	                    }
	                }
	            } catch (StaleElementReferenceException e) {
	                // Log the exception and retry
	                System.out.println("Stale element reference, retrying...");
	            }
	        }
	        
	        
	   
		
	}

}
