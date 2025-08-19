package priority_practiceTesting;

import org.testng.annotations.Test;

public class Priority_Test {
	
	@Test(priority=2)
	public void abc() {
		
		System.out.println("abc---0");
	}
	@Test(priority=1)
	public void b$ac() {
		System.out.println("bac$---0");
	}
	@Test(priority=1)
	public void $zudio() {
		System.out.println("$zudio---0");
	}
	
	@Test(priority=1)
	public void Bbb() {
		System.out.println("Bbb---0");
	}
	
	@Test(priority=1)
	public void _zxx() {
		System.out.println("_zxx---0");
	}
	
	@Test(priority=3)
	public void aaa() {
		System.out.println("aaa---0");
	}
	
	
	@Test(priority=0)
	public void adda() {
		System.out.println("adda---0");
	}

	@Test(priority=0)
	public void c_ad() {
		System.out.println("c_ad---0");
	}
	
	
	@Test(priority=-3)
	public void abs() {
		System.out.println("abs---0");
	}
	
	@Test(priority=-2)
	public void Pl() {
		System.out.println("Pl---0");
	}
	
	@Test(priority=-1)
	public void aa$aaa() {
		System.out.println("aa$aaa---0");
	}
		
	@Test
	public void zumba() {
		System.out.println("zumba---0");
	}
	
	@Test
	public void yamuna() {
		System.out.println("yamuna---0");
	}
	
}
