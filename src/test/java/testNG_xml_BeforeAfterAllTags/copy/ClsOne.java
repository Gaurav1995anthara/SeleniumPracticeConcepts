package testNG_xml_BeforeAfterAllTags.copy;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Ignore;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ClsOne {
	
	@BeforeSuite
	public void beforeSUITE() {
		System.out.println("beforeSUITE1");
	}
	
	@BeforeTest
	public void beforeTEST() {
		System.out.println("beforeTEST1");
	}

	@BeforeClass
	public void beforeCLASS() {
		System.out.println("beforeCLASS1");
	}
	
	@BeforeMethod
	public void setup() {
		System.out.println("beforeMethod1");
	}
	
	@Ignore
	@Parameters({"username","password"})
	@Test(priority=1)
	public void Pktwoo(@Optional("IamOptional-gaurav") String username, String password) {
		System.out.println("Pktwoo--------------------" + username + "-----------" + password);
	}
	
	
	@Test(groups="reg")
	public void Pkone() {
		System.out.println("Pkone");
	
	}
	
	@Test(priority=0, groups="smoke")
	public void Pkthreee() {
		System.out.println("Pkthreee");
	}
	
	@AfterMethod
	public void end() {
		System.out.println("afterMethod1");
	}
	
	@AfterClass
	public void afterCLASS() {
		System.out.println("afterCLASS1");
	}
	
	@AfterTest
	public void afterTEST() {
		System.out.println("afterTEST1");
	}
	@AfterSuite
	public void afterSUITE() {
		System.out.println("afterSUITE1");
	}
}
