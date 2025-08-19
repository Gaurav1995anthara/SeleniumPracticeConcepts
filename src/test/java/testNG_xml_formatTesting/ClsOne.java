package testNG_xml_formatTesting;

import static org.testng.Assert.assertEquals;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class ClsOne {

	@Test
	public void Pktwoo() {
		System.out.println("Pktwoo");
		
	}
	
	@Test
	public void Pkone() {
		/*
		SoftAssert s = new SoftAssert();
		
		
		String a = "pk";
		String b = "kk";
		assertEquals(a, b);
		
		s.assertAll();
		*/
		
		System.out.println("Pkone");
	}
	
	@Test
	public void Pksthreee() {
		System.out.println("Pksthreee");
	}
}
