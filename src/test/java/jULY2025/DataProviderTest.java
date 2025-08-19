package jULY2025;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderTest {

	
	@Test(dataProvider="DP")
	public static void cred(String username, String password) {
		
		System.out.println(username + "---" + password);
	}
	
	
	@DataProvider
	public Object[][] DP() {
		return new Object[][] {
			{"gaurav","test1"},
			{"ravi", "test2"},
			{"ram" , "test3"}
		};
		
	}
}
