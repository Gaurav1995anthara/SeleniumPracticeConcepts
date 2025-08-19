package seleniumtest;

import org.testng.IAnnotationTransformer;
import org.testng.IClassListener;
import org.testng.IReporter;
import org.testng.ISuiteListener;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class Listn implements ITestListener, IClassListener, ISuiteListener, IAnnotationTransformer, IReporter{

	
	 public  void onTestStart(ITestResult result) {
		    System.out.println("startttttttttttt");
		  }

		  /**
		   * Invoked each time a test succeeds.
		   *
		   * @param result <code>ITestResult</code> containing information about the run test
		   * @see ITestResult#SUCCESS
		   */
		  public  void onTestSuccess(ITestResult result) {
			  System.out.println("successssss");
		  }

		  /**
		   * Invoked each time a test fails.
		   *
		   * @param result <code>ITestResult</code> containing information about the run test
		   * @see ITestResult#FAILURE
		   */
		   public void onTestFailure(ITestResult result) {
		    System.out.println("failueeeee");
		  }
		   
		    public void onStart(ITestContext context) {
			    System.out.println("start maaaadooooo");
			  }

			  /**
			   * Invoked after all the test methods belonging to the classes inside the &lt;test&gt; tag have
			   * run and all their Configuration methods have been called.
			   *
			   * @param context The test context
			   */
			   public void onFinish(ITestContext context) {
			   System.out.println("finish karrrrrrrooo");
			  }
}
