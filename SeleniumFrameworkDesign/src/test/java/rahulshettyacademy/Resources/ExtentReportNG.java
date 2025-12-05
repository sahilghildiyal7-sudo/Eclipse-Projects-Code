package rahulshettyacademy.Resources;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportNG {
	static ExtentReports extent;
	
	public static ExtentReports getReportObject()
	{
	//ExtentSparkReporter , ExtentReports	
	String path=System.getProperty("user.dir")+"\\reports\\index.html";

	ExtentSparkReporter reporter=new ExtentSparkReporter(path);

	reporter.config().setReportName("We Automation Result");

	reporter.config().setDocumentTitle("Test Results");

	extent=new ExtentReports();

	extent.attachReporter(reporter);

	extent.setSystemInfo("Tester", "Ramesh K");
	return extent;

}
}
