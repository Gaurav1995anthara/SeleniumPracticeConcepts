package dataProviderLearning;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class TestClasses {

	
	
	@Test(dataProvider="tdata",dataProviderClass=SeparateClass.class)
	public void setup(String name, String age) {
		
		
		System.out.println("testcaseExecution name ---> " + name);
		System.out.println("testcaseExecution age ----> " + age);
		
	}
	
	
}