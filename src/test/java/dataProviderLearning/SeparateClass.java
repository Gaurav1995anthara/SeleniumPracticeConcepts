package dataProviderLearning;

import org.testng.annotations.DataProvider;

public class SeparateClass {

	
	@DataProvider(name="tdata")
	public String[][] dataSupplier() {
		
		String datas[][] = {{"gaurav1","123"},{"varma1","432"},{"laearn1","98776"}};
		return datas;
}
}
