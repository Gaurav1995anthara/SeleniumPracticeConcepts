package sameer;

import org.testng.annotations.Test;

public class SamplePage extends BaseTest{
	
	@Test
	public void sample() {
		System.out.println("a6");
		HomePage hm = new HomePage(getDriver());
		System.out.println("a7");
		
	}
	

}
