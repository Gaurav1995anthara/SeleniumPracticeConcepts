package takingScreenshotForFailedTestcases;

import java.io.IOException;

import org.testng.ITestListener;
import org.testng.ITestResult;

public class CustomListner implements ITestListener{

	public void onTestFailure(ITestResult result) {
	    
		System.out.println("Failed");
		
		try {
			Base.captureScreenshotss(result.getMethod().getMethodName());
		} catch (IOException e) {
			e.printStackTrace();
		}
		
	  }
}
