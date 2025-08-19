package extentReportDemo;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

@Listeners(Listennn.class)
public class ReportPK extends Base{

	public static ExtentSparkReporter spartReporter;
	public static ExtentReports reporter; 

	@BeforeSuite
	public static ExtentReports ReportGen() {

		spartReporter = new ExtentSparkReporter(System.getProperty("user.dir") + "/reports/Extent.html");
		spartReporter.config().setReportName("ExtentReportGV");
		spartReporter.config().setDocumentTitle("TitleGV");

		reporter = new ExtentReports();
		reporter.attachReporter(spartReporter);
		return reporter;

	}


	@BeforeMethod
	public void setup() {
		initialize();
	}

	@Test
	public void test01() {
		//		ExtentTest  test = reporter.createTest("testexe");
		Assert.assertTrue(false);
	}
	
	@Test
	public void test02() {
		//		ExtentTest  test = reporter.createTest("testexe");
		Assert.assertTrue(true);
	}
	
	
	@AfterMethod
	public void teardown() {
		closedriver();
	}
	

	

}
