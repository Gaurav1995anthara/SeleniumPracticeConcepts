package checkRetryPractice;

import org.testng.IRetryAnalyzer;

public class RetryAnalyzer implements IRetryAnalyzer{

	int counter = 0;
	int retryLimit = 2;
	
	@Override
	public boolean retry(org.testng.ITestResult result) {
		
		if(counter < retryLimit) {
			
			counter++;
			return true;
		}
		
		return false;
	}
}
