package rahulshettyacademy.ExtentReports;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReport {
	ExtentReports extent;
	
	@BeforeTest
	public void Config()
	{
	
	//ExtentSparkReporter , ExtentReports	
		String path=System.getProperty("user.dir")+"\\reports\\index.html";

		ExtentSparkReporter reporter=new ExtentSparkReporter(path);

		reporter.config().setReportName("We Automation Result");

		reporter.config().setDocumentTitle("Test Results");

		extent=new ExtentReports();

		extent.attachReporter(reporter);

		extent.setSystemInfo("Tester", "Ramesh K");
		
	}
	
	
	@Test
	public void ExtentReportDemo()
	{
		extent.createTest("initial demo");
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/");
		System.out.println(driver.getTitle());
		extent.flush();
	}

}
