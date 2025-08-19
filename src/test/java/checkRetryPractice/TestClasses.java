package checkRetryPractice;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TestClasses {

//	@Test(retryAnalyzer = checkRetryPractice.RetryAnalyzer.class)
	@Test
	public static void test01() {
		Assert.assertFalse(true);
	}
	
	@Test
	public static void test02() {
		Assert.assertFalse(true);
	}
}
