package fromNaveen;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BackgroundColorandUnderline {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 WebDriver driver = new ChromeDriver();
	        driver.get("https://example.com");

	        // Locate the element containing the highlighted and underlined text
	        WebElement textElement = driver.findElement(By.xpath("//p[contains(text(),'Important Note')]"));

	        // Check for highlight (background-color)
	        String bgColor = textElement.getCssValue("background-color");
	        System.out.println("Background color: " + bgColor);

	        // Check for underline (text-decoration)
	        String textDecoration = textElement.getCssValue("text-decoration-line");
	        System.out.println("Text Decoration: " + textDecoration);

	        // Validation logic
	        boolean isHighlighted = bgColor != null && !bgColor.equals("rgba(0, 0, 0, 0)") && !bgColor.equals("transparent");
	        boolean isUnderlined = textDecoration.contains("underline");

	        if (isHighlighted && isUnderlined) {
	            System.out.println("Text is both highlighted and underlined.");
	        } else {
	            System.out.println("Text is NOT highlighted and underlined.");
	        }

	        driver.quit();
	    }
	}

}
