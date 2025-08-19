package testNG_xml_formatTesting;


import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ClsThree {
	
	@BeforeSuite
	public void beforesuite() {
		System.out.println("before suite");
	}
	
	@BeforeTest
	public void beforetest() {
		System.out.println("before test");
	}
	
	@BeforeClass
	public void beforeclass() {
		System.out.println("before class");
	}
	
	@BeforeMethod
	public void beforemethod() {
		System.out.println("before method");
	}
	
	@Test
	public void Threeonee()
	{
		System.out.println("Threeonee");
	}
	
	
	@Test(groups="smoke")
	public void ThreeTwooo() {
		
		System.out.println("ThreeTwooo -- " );
	}
	
	
	@Test
	public void ThreesThreee() {
		System.out.println("ThreesThreee-- "  );
	}
	
	
	@Test(groups={"smoke","sanity"})
	public void ThreeFourr() {
		System.out.println("ThreeFourr");
	}

	
	@AfterSuite
	public void Aftersuite() {
		System.out.println("After suite");
	}
	
	@AfterTest
	public void Aftertest() {
		System.out.println("After test");
	}
	
	@AfterClass
	public void Afterclass() {
		System.out.println("After class");
	}
	
	@AfterMethod
	public void Aftermethod() {
		System.out.println("After method");
	}
}
