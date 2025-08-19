package extentReportDemo;

import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

public class Listennn implements ITestListener {

	 
	ExtentReports test = ReportPK.ReportGen();
	ExtentTest results;
	
	 public void onTestStart(ITestResult result) {
		   
		 results  =  test.createTest(result.getMethod().getMethodName());
		  
		  }

		
	 public void onTestSuccess(ITestResult result) {
		   
		 results.log(Status.PASS, "yahoo pass");
		  }

		 
	 public void onTestFailure(ITestResult result) {
		 try {
			String path1 = Base.captureScreenshotp1(result.getMethod().getMethodName());
			results.addScreenCaptureFromPath(path1, result.getMethod().getMethodName());
		} catch (IOException e) {
			
			e.printStackTrace();
		}  
		 results.log(Status.FAIL, "ayoo fail");
		 results.fail(result.getThrowable());
		  }
	 
	 
	 public void onFinish(ITestContext context) {
		 test.flush();
		  }

}
