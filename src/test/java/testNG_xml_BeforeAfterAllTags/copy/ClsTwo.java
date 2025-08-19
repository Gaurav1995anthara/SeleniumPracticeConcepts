package testNG_xml_BeforeAfterAllTags.copy;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ClsTwo {

	@BeforeSuite
	public void beforeSUITE() {
		System.out.println("beforeSUITE2");
	}
	
	@BeforeTest
	public void beforeTEST() {
		System.out.println("beforeTEST2");
	}

	@BeforeClass
	public void beforeCLASS() {
		System.out.println("beforeCLASS2");
	}
	
	@BeforeMethod
	public void setup() {
		System.out.println("beforeMethod2");
	}
	
	
	@Test(groups="sanity")
	public void Jkone() {
		System.out.println("Jkone");
	}
	
	
	@Test(groups="smoke")
	public void Jktwoo() {
		System.out.println("Jktwoo");
	}
	
	@Test
	public void JkThree() {
		System.out.println("JkThree");
	}
	
	
	@AfterMethod
	public void end() {
		System.out.println("afterMethod2");
	}
	
	@AfterClass
	public void afterCLASS() {
		System.out.println("afterCLASS2");
	}
	
	@AfterTest
	public void afterTEST() {
		System.out.println("afterTEST2");
	}
	@AfterSuite
	public void afterSUITE() {
		System.out.println("afterSUITE2");
	}
}
