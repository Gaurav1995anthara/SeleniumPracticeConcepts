package dataProviderLearning;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class ObjectArrayDataProvider {

	

	@Test(dataProvider="tdata")
	public void setup(Object fname, Object lname, Object age, Object level) {
		
		
		System.out.println("testcaseExecution fname ---> " + fname);
		System.out.println("testcaseExecution lname ---> " + lname);
		System.out.println("testcaseExecution age ----> " + age);
		System.out.println("testcaseExecution level ----> " + level);
		
	}
	
	@DataProvider(name="tdata")
	public Object[][] dataSupplier() {
		
		Object datas[][] = {{"gaurav1","varma",123,3},{"varma1","suraj",345,4},{"laearn1","pank",234,5}};
		return datas;
}
}