package priority_practiceTesting;

import org.testng.annotations.Test;

public class Priority_Test1 {

	@Test(priority=2)
	public void abc() {
		
		System.out.println("abc---1");
	}
	@Test(priority=1)
	public void bac() {
		System.out.println("bca---1");
	}
	@Test(priority=-1)
	public void zudio() {
		System.out.println("zudio---1");
	}
	@Test(priority=3)
	public void aaa() {
		System.out.println("aaaa---1");
	}
	@Test
	public void bbb() {
		System.out.println("bbb---1");
	}

}
