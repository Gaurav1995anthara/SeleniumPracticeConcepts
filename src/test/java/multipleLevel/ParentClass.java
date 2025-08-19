package multipleLevel;

import org.testng.annotations.Test;

public class ParentClass {

	@Test
	public void Padd() {
		
		System.out.println("Padd");
	}
	
	@Test
	public void $Paasub() {
		System.out.println("Paasub");
	}
}

class ChildClass extends ParentClass{
	@Test	
public void Cadd() {
		
		System.out.println("Cadd");
	}
	@Test
	public void $Caasub() {
		System.out.println("Caasub");
	}
	@Test
	public void cmul() {
		System.out.println("Cmul");
	}
}
