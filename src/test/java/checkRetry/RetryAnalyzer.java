package checkRetry;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer {
	
	int count = 0;
	int retryRun = 2;
	public boolean retry(ITestResult result) {
		
		if(count < retryRun) {
			
			count++;
			return true;
		}else
			return false;
	}

}
