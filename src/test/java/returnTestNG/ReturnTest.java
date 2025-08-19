package returnTestNG;

import org.testng.annotations.Test;

public class ReturnTest {
	
	@Test
	public String nowReturn() {
		
		System.out.println("return type method");
		return "gaurav";
	}
	
	@Test
	public void normal() {
		System.out.println("normal");
		String res = nowReturn();
		System.out.println(res);
	}

}