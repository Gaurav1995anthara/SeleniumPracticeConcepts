package Basics;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

import org.testng.IAnnotationTransformer;
import org.testng.annotations.ITestAnnotation;

public class RetryTestNGListner implements IAnnotationTransformer {

	public void tranform(ITestAnnotation annotation, Class testclass, Constructor testconstructor, Method testmethod) {
		
		annotation.setRetryAnalyzer(RetryAnalyzer.class);
	}
}
