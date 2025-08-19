package checkRetry;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TestExecution {

	
	@Test //(retryAnalyzer = checkRetry.RetryAnalyzer.class)
	public void add() {
		System.out.println("add");
		Assert.assertEquals(false, true);
	}
	
	
	@Test
	public void sub() {
		System.out.println("sub");
		Assert.assertEquals(false, true);
	}
}
