package extentReports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class Utility {

	public static ExtentReports reports() {
		
		ExtentSparkReporter reporter = new ExtentSparkReporter("");
		reporter.config().getDocumentTitle();
		
		
		ExtentReports reports = new ExtentReports();
		reports.attachReporter(reporter);
		return reports;
	}
}
