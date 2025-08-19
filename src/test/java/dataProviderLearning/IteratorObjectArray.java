package dataProviderLearning;

import java.util.ArrayList;
import java.util.Iterator;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class IteratorObjectArray {


	@Test(dataProvider="tdata")
	public void setup(Object name, Object age, Object lname, Object level) {
		
		
		System.out.println("testcaseExecution name ---> " + name);
		System.out.println("testcaseExecution name ---> " + age);
		System.out.println("testcaseExecution name ---> " + lname);
		System.out.println("testcaseExecution name ---> " + level);
	
		
	}
	
	@DataProvider(name="tdata")
	public Iterator<Object[]> dataSupplier() {
		
		ArrayList<Object[]> list = new ArrayList<>();
		list.add(new Object[] {"garav",28,"varma",4});
		list.add(new Object[] {"garav11",238,"varma111",4111});
		list.add(new Object[] {"garav222",2448,"varma222",42222});
		return list.iterator();
		
		
}
}
