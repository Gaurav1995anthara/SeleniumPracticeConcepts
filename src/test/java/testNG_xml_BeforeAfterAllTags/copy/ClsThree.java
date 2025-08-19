package testNG_xml_BeforeAfterAllTags.copy;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;


@Test(groups="pks")
public class ClsThree {
	
	@BeforeSuite
	public void beforeSUITE() {
		System.out.println("beforeSUITE3");
	}
	
	@BeforeTest
	public void beforeTEST() {
		System.out.println("beforeTEST3");
	}

	@BeforeClass
	public void beforeCLASS() {
		System.out.println("beforeCLASS3");
	}
	
	@BeforeMethod
	public void setup() {
		System.out.println("beforeMethod3");
	}
	
	
	@Test(priority=-1)
	public void Threeonee()
	{
		System.out.println("Threeonee");
	}
	
	
	@Test(groups="reg")
	public void ThreeTwooo() {
		
		System.out.println("ThreeTwooo");
	}
	
	@Test(priority=0,groups="smoke")
	public void ThreeThreee() {
		System.out.println("ThreeThreee");
	}
	
	
	@Test(priority=2, groups="sanity")
	public void ThreeFourr() {
		System.out.println("ThreeFourr" );
	}
	
	
	@AfterMethod
	public void end() {
		System.out.println("afterMethod3");
	}
	
	@AfterClass
	public void afterCLASS() {
		System.out.println("afterCLASS3");
	}
	
	@AfterTest
	public void afterTEST() {
		System.out.println("afterTEST3");
	}
	@AfterSuite
	public void afterSUITE() {
		System.out.println("afterSUITE3");
	}

}
