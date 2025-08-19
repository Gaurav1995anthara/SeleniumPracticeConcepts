package dataProviderLearning;

import java.util.ArrayList;
import java.util.Iterator;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class IteratorList {

	

	@Test(dataProvider="tdata")
	public void setup(Object obj) {
		
		
		System.out.println("testcaseExecution name ---> " + obj);
	
		
	}
	
	@DataProvider(name="tdata")
	public Iterator<Object> dataSupplier() {
		
		ArrayList<Object> list = new ArrayList<>();
		list.add("gaurav");
		list.add("varma");
		list.add("unni");
		
		return list.iterator();
		
		
}
}