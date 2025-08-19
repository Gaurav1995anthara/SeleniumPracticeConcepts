package takingScreenshotForFailedTestcases;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(CustomListner.class)
public class TestClass extends Base {

	@BeforeMethod
	public void setup() {
		initialize();
	}
	
	@Test
	public void test01() {
		Assert.assertTrue(false);
	}
	
	@AfterMethod
	public void teardown() {
		closedriver();
	}
}
