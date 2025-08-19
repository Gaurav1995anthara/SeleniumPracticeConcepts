package singletonDesignPatternPreventFromSerialization;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

public class MainClass {

	public static void main(String[] args) throws NoSuchMethodException, SecurityException, InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException, ClassNotFoundException, IOException {
		// TODO Auto-generated method stub

		CreateDriver instance1 = CreateDriver.getInstance();
		
		// serilization - pojo to json/xml/byte code
		
		ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("obj.json"));
		out.writeObject(instance1);
		out.close();
		
		// de-serilization - json/xml/byte code to pojo (java class)
		
		ObjectInputStream in = new ObjectInputStream(new FileInputStream("obj.json"));
		CreateDriver instance2 = (CreateDriver) in.readObject();
		in.close();
		
		System.out.println(instance1.hashCode());
		System.out.println(instance2.hashCode());
		
	}

}
