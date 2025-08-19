package s_learnings_all_aaaaaaaaaaaaaaa;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Start {

	public static void main(String[] args) {
		
	//	SearchContext sc = new ChromeDriver();
	//	ChromeDriver ch = (ChromeDriver) sc;
	//	ch.get("");
		
		
		WebDriver driver = new ChromeDriver();
		driver.get("https:\\www.google.com");
		
		driver.manage().window().fullscreen();
		// cookies :- addCookie, deleteCookie, deleteCookieNamed, deleteAllCookies, getCookie, timeouts, window
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.pollingEvery(Duration.ofSeconds(20));
		wait.withTimeout(Duration.ofSeconds(20));
		
		wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(null));
		
		driver.switchTo().frame(1);
		
		Actions ac = new Actions(driver);
		
	}

}
