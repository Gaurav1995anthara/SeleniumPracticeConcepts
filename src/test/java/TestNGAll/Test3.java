package TestNGAll;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Test3 {

	@BeforeTest
	public void beforeTest() {
		System.out.println("before testCCCCCCCC");
	}
	
	@BeforeClass
	public void beforeClass() {
		System.out.println("before classCCCCCCCCCC");
	}
	@Test
	public void TestCone() {
		System.out.println("testCone");
	}
	
	
	
	@Test(groups= {"smoke"})
	public void TestCtwo() {
		System.out.println("testCtwo");
	}
	
	@Test(groups= {"sanity"})
	public void TestCthree() {
		System.out.println("testCthree");
	}
	
	@AfterClass
	public void afterClass() {
		System.out.println("after classCCCCCCC");
	}
	
	@AfterTest
	public void afterTest() {
		System.out.println("after testCCCCCCCCCCCCC");
	}
	
}
