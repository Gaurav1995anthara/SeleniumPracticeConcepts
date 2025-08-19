package excel;

import java.io.IOException;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class UserTest {

	  @DataProvider(name = "userData")
	    public Object[][] getUserData() throws IOException {
		  String excelpath = "C:\\SDFS_workspace\\seleniumtest\\ExcelData\\WriteToExcel.xlsx";
	        String sheetName = "sheets";
	        return DP.learns(excelpath, sheetName);
	    }

	    @Test(dataProvider = "userData")
	    public void testUserDetails(String empid, String name, String designation, String country) {
	        System.out.println("Testing: " + empid + " " + name + " | " + designation + " | " + country);
	        // Example: Web interaction can go here using Selenium
	        // driver.findElement(...).sendKeys(firstName);
	    }
}
