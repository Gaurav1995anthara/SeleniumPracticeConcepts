package singletonDesignPatternPreventFromSerialization;

import java.io.Serializable;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
// 4 steps in singleton design pattern

// Singleton is for the purpose of creating a Single object of class throughout the execution which we need in case of Webdriver
//we are restricting class to return a single instance.
public class CreateDriver implements Serializable{

	// create a private static instance of the class (1)
	private static CreateDriver INSTANCE;
	

	
	// create a private constructor, to avoid others to create an object  (2)
	// since it is private constructor connot create a object of this class
	
	// We can break singleton design pattern by reflection API and how to prevent it
	private CreateDriver() {
		
		if(INSTANCE != null) {
			throw new IllegalArgumentException("cannot create new instance");
		}
	}
	
	// public static method to provide access to the object only once   (3)
	public static CreateDriver getInstance() {
		
		if(INSTANCE == null) {
			
			INSTANCE = new CreateDriver();
		}
		return INSTANCE;
	}
	
	// to access the method  (4)
	public void display() {
		System.out.println("displays");
	}
	
	
	public Object readResolve() {
		return getInstance();
		
	}

	// as per naveen
	/*
public static CreateDriver getInstance() {
		
		if(INSTANCE == null) {
			synchronized (CreateDriver.class)
			if(INSTANCE == null) {
			INSTANCE = new CreateDriver();
			}
		}
		return INSTANCE;
	}
	*/
}
