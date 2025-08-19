package allListeners;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class PTest1 {

	@BeforeSuite
	public void BeforeS() {
		
		System.out.println("before suite");
	}
	
	@BeforeTest
	public void BeforeT() {
		
		System.out.println("before test");
	}
	
	@BeforeClass
	public void BeforeC() {
		
		System.out.println("before class");
	}
	
	@BeforeMethod
	public void setupp() {
		
		System.out.println("set uppp");
	}
	
	@Test
	public void test1() {
		
		System.out.println("test1");
	}
	
	@Test
	public void test2() {
		
		System.out.println("test2");
	}
	
	@Test
	public void test3() {
		
		System.out.println("test3");
	}
	
	@Test
	public void test4() {
		
		System.out.println("test4");
	}
	
	@AfterMethod
	public void afterM() {
		System.out.println("after method");
	}
	
	@AfterSuite
	public void AeforeS() {
		
		System.out.println("Aefore suite");
	}
	
	@AfterTest
	public void AforeT() {
		
		System.out.println("Aefore test");
	}
	
	@AfterClass
	public void AeforeC() {
		
		System.out.println("Aefore class");
	}
}
