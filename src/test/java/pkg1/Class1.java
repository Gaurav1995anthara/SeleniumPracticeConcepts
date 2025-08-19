package pkg1;

import org.testng.annotations.Test;

public class Class1 {

	@Test(priority=1)
	public void b$ac() {
		System.out.println("bac$---0");
	}
	@Test(priority=1)
	public void $zudio() {
		System.out.println("$zudio---0");
	}
	
	@Test
	public void Bbb() {
		System.out.println("Bbb---0");
	}
	
	@Test(priority=-3)
	public void _zxx() {
		System.out.println("_zxx---0");
	}
}
