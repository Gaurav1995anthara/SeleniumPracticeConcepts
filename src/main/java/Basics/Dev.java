package Basics;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.HasDevTools;
import org.openqa.selenium.devtools.v85.emulation.Emulation;

import net.bytebuddy.dynamic.DynamicType.Builder.RecordComponentDefinition.Optional;

public class Dev {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();	
		DevTools devTools = ((HasDevTools) driver).getDevTools();
	    devTools.createSession();
	    // view in mobile format
	    devTools.send(Emulation.setDeviceMetricsOverride(600, 1000, 50, true, java.util.Optional.empty() ,  java.util.Optional.empty(),  java.util.Optional.empty(),  java.util.Optional.empty(),  java.util.Optional.empty(),  java.util.Optional.empty(),  java.util.Optional.empty(),  java.util.Optional.empty()));
	    
	    //devTools.send(Network.send)
		
		driver.get("https://www.rahulshettyacamedy.com");
	}

}
