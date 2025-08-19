package prio;

import org.testng.annotations.Test;

public class Bhav {

	@Test(priority=1)
	public void asub1() {
		System.out.println("sub1");
	}
	
	@Test(priority=2)
	public void asub2() {
		System.out.println("sub2");
	}
	
	@Test(priority=3)
	public void asub3() {
		System.out.println("sub3");
	}
	
	@Test(priority=4)
	public void asub4() {
		System.out.println("sub4");
	}
}
