package extentReports;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

public class Listnerss implements ITestListener{
	
	ExtentTest test;
	ExtentReports uti = Utility.reports();
	
	public void onTestStart(ITestResult result) {
	   
		test = uti.createTest(result.getMethod().getMethodName());
	  }

	  /**
	   * Invoked each time a test succeeds.
	   *
	   * @param result <code>ITestResult</code> containing information about the run test
	   * @see ITestResult#SUCCESS
	   */
	public void onTestSuccess(ITestResult result) {
	    // not implemented
		test.log(Status.PASS, "passes");
	  }

	  /**
	   * Invoked each time a test fails.
	   *
	   * @param result <code>ITestResult</code> containing information about the run test
	   * @see ITestResult#FAILURE
	   */
	public void onTestFailure(ITestResult result) {
	    test.fail(result.getThrowable());
	    // call screenshot method and get the file path
	    String filename = callingscreenshotmethod();
	    // add the screenshot path
	    test.addScreenCaptureFromPath(filepath, result.getMethod().getMethodName());
	  }

	  /**
	   * Invoked each time a test is skipped.
	   *
	   * @param result <code>ITestResult</code> containing information about the run test
	   * @see ITestResult#SKIP
	   */
	public void onTestSkipped(ITestResult result) {
	    // not implemented
	  }
	
	public void onStart(ITestContext context) {
		    // not implemented
		  }

		  /**
		   * Invoked after all the test methods belonging to the classes inside the &lt;test&gt; tag have
		   * run and all their Configuration methods have been called.
		   *
		   * @param context The test context
		   */
	public void onFinish(ITestContext context) {
		uti.flush();
		
		  }
}
