package jan_25_checkRetryAnalyzer;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestClasss extends BaseClasss{

	@BeforeMethod
	public static void beforeTest() {
		setup();
	}
	
	@Test
	public static void test1() {
		System.out.println("test1");
		Assert.assertTrue(false);
	}
	
	@Test
	public static void test2() {
		System.out.println("test2");
		Assert.assertTrue(true);
	}
	
	@Test
	@AfterMethod
	public static void afterTest() {
		teardown();
	}
}
