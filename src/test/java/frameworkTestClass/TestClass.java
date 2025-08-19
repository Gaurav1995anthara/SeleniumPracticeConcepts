package frameworkTestClass;

import org.testng.annotations.Test;

import testBase.TestBase;

public class TestClass extends TestBase{

	@Test
	public void testOne() {
		System.out.println("one");
	}
	
	@Test
	public void testTwo() {
		System.out.println("two");
	}
	
	@Test
	public void testThree() {
		System.out.println("Three");
	}
	
	@Test
	public void testfour() {
		System.out.println("four");
	}
}
