package jan_25_TakesScreenshot_for_failed_testcase;

import java.io.IOException;

import org.testng.ITestListener;
import org.testng.ITestResult;

public class ProjectListeners implements ITestListener {

	 public void onTestFailure(ITestResult result) {
		    
		 try {
			BaseClass.captureScreenshot(result.getMethod().getMethodName());
		} catch (IOException e) {
			e.printStackTrace();
		}
	 }
	
}
