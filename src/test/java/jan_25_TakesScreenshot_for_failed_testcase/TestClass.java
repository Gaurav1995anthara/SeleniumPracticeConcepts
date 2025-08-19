package jan_25_TakesScreenshot_for_failed_testcase;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(ProjectListeners.class)
public class TestClass extends BaseClass{

	@BeforeMethod
	public static void beforeTest() {
		setup();
	}

	@Test
	public static void test1() {
		System.out.println("test1");
		Assert.assertTrue(true);
	}

	@Test
	public static void test2() {
		System.out.println("test1");
		Assert.assertTrue(false);
	}

	@Test
	public static void test3() {
		System.out.println("test1");
		Assert.assertTrue(true);
	}

	@AfterMethod
	public static void afterTest() {
		tearDown();
	}
}
