package seleniumtest;

import org.testng.annotations.Test;

// If we don't provide priority It will run based on Alphabitical order, here first A then B.
// I gave priority for 2 testcase but remaing 2 testcase I did't provide priority, it will consider 0 and alphabitical

public class Prioritys {

	@Test(priority=1)
	public void B() {
		
		System.out.println("B");
	}
	
	@Test(priority=2)
	public void A() {
		System.out.println("A");
	}
	
	@Test(priority=-2)
	public void C() {
		System.out.println("C");
	}
	
	@Test(priority=0)
	public void D() {
		System.out.println("Boss");
	}
	
	@Test(priority=-1)
	public void E() {
		System.out.println("E");
	}
	
	@Test
	public void AA() {
		System.out.println("AA");
	}
	
	@Test
	public void BB() {
		System.out.println("BB");
	}
}
