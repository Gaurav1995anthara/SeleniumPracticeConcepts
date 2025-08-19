package jan_25_checkRetryAnalyzer;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryClasss implements IRetryAnalyzer{
	
	int count = 0;
	int no_of_try = 2;
	@Override
	public boolean retry(ITestResult result) {
		
		if(count < no_of_try) {
			count++;
			return true;
		}
		return false;
	}
	
	

}
