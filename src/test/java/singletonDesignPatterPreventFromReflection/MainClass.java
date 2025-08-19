package singletonDesignPatterPreventFromReflection;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

public class MainClass {

	public static void main(String[] args) throws NoSuchMethodException, SecurityException, InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException {
		// TODO Auto-generated method stub

		CreateDriver instance1 = CreateDriver.getInstance();
		CreateDriver instance2 = null;
		
		Constructor<CreateDriver> con = CreateDriver.class.getDeclaredConstructor();
		con.setAccessible(true);
		instance2 = con.newInstance();
		
		System.out.println(instance1.hashCode());
		System.out.println(instance2.hashCode());
		
	}

}
