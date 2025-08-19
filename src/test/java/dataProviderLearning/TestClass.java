package dataProviderLearning;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class TestClass {

	
	@Test(dataProvider="tdata")
	public void setup(String name, String age) {
		
		System.out.println("testcaseExecution name ---> " + name);
		System.out.println("testcaseExecution age ----> " + age);
		
	}
	
	@DataProvider(name="tdata")
	public String[][] dataSupplier() {
		
		String datas[][] = {{"gaurav1","123"},{"varma1","432"},{"laearn1","98776"}};
		return datas;
	}
}
