package TestNGAll;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.annotations.Test;

public class Test2 {

	@BeforeTest
	public void beforeTest() {
		System.out.println("before test2222");
	}
	
	@BeforeClass
	public void beforeClass() {
		System.out.println("before class22222");
	}
	
	@Test(enabled=false)
	public void TestBone() {
		System.out.println("testBone");
	}
	
	@Test(groups= {"smoke"})
	public void TestBtwo() {
		System.out.println("testBtwo");
	}
	
	@Parameters("url")
	@Test(groups= {"smoke","sanity"})
	public void TestBthree(String urls) {
		System.out.println("testBthree" + " "+ urls);
	}
	
	@Test
	public void TestBfour() {
		System.out.println("testBfour");
	}
	@AfterClass
	public void afterClass() {
		System.out.println("after classBBBBB");
	}
	
	@AfterTest
	public void afterTest() {
		System.out.println("after testBBBBB");
	}
}
