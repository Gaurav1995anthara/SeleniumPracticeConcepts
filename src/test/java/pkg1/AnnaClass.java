package pkg1;

import org.testng.annotations.Test;

public class AnnaClass {

	@Test
	public void b$ac() {
		System.out.println("pkg1--bac$---0");
	}
	@Test(priority=1)
	public void $zudio() {
		System.out.println("pkg1--$zudio---0");
	}
	
	@Test
	public void Bbb() {
		System.out.println("pkg1--Bbb---0");
	}
	
	@Test(priority=-1)
	public void _zxx() {
		System.out.println("pkg1--_zxx---0");
	}
}
