package prio;

import org.testng.annotations.Test;

public class Gass {

	@Test(priority=1)
	public void add1() {
		System.out.println("add1");
	}
	
	@Test(priority=2)
	public void add2() {
		System.out.println("add2");
	}
	
	@Test(priority=3)
	public void add3() {
		System.out.println("add3");
	}
	
	@Test(priority=4)
	public void add4() {
		System.out.println("add4");
	}
	
}
