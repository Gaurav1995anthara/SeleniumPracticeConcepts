package Basics;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TbTest {

	//@Test(retryAnalyzer = RetryAnalyzer.class)
	@Test
	public void add() {
		System.out.println("ADD");
		Assert.assertEquals(false, true);
	}
}
