package Empedance.CyientDLMAutomation;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class ReportSection {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		// For Report Section
		String Section = "Report";

		// Enter the initial Date format should be in (day-month-year)
		String InitialDate = "16-11-2025";

		// Enter the final Date format should be in (day-month-year)
		String FinalDate = "20-11-2025";
		
		// Enter WeeklyReportInitialDate Date format should be in (day-month-year)
		String WeeklyReportInitialDate= "25-11-2025";
		
		// Enter WeeklyReportFinalDate Date format should be in (day-month-year)
		String WeeklyReportFinalDate="27-11-2025";
		
		String ReportInnerSection ="ICT";
		ChromeOptions options = new ChromeOptions();
		Map<String, Object> prefs = new HashMap<>();
		prefs.put("profile.password_manager_leak_detection", false);
		prefs.put("profile.credentials_enable_service", false);
		options.setExperimentalOption("prefs", prefs);
		WebDriver driver = new ChromeDriver(options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("http://64.227.131.200:5000/");
		driver.manage().window().maximize();
		driver.findElement(By.cssSelector("input[placeholder='Enter Username']")).sendKeys("sahil");
		driver.findElement(By.cssSelector("input[placeholder='Password']")).sendKeys("1234");
		driver.findElement(By.cssSelector("button[type='submit']")).click();
		Thread.sleep(2000);
		List<WebElement> LeftMenuBarSections = driver.findElements(By.cssSelector("span[class='z-10']"));
		for (int i = 0; i < LeftMenuBarSections.size(); i++) {
			String RequiredSection = LeftMenuBarSections.get(i).getText().trim();
			if (RequiredSection.equalsIgnoreCase(Section)) {
				driver.findElements(By.cssSelector("span[class='z-10']")).get(i).click();
				break;
			}
		}
		Thread.sleep(2000);
		driver.findElement(By.xpath("//label[text()='Date Range']/following::input[@type='date'][1]"))
				.sendKeys(InitialDate);
		Thread.sleep(2000);
		driver.findElement(By.xpath("//label[text()='Date Range']/following::input[@type='date'][2]"))
				.sendKeys(FinalDate);
		 List<WebElement> ReportInnerAllSec=driver.findElements(By.cssSelector("span[class='text-sm font-medium']"));
		  for(int i=0;i<ReportInnerAllSec.size();i++)
		  {
			  String ReportRequiredSection=ReportInnerAllSec.get(i).getText();
			  if(ReportRequiredSection.equalsIgnoreCase(ReportInnerSection))
			  {
				  Thread.sleep(2000);
				  driver.findElements(By.cssSelector("span[class='text-sm font-medium']")).get(i).click();
				  break;
			  }
			  
		  }
		  Thread.sleep(2000);
		  driver.findElement(By.cssSelector("button[type='submit']")).click();
		  Thread.sleep(2000);
		  driver.findElement(By.cssSelector("a[class*='min-w-[100%] ']")).click();
			driver.findElement(By.xpath("//label[text()='Date Range']/following::input[@type='date'][1]"))
			.sendKeys(WeeklyReportInitialDate);
	Thread.sleep(2000);
	driver.findElement(By.xpath("//label[text()='Date Range']/following::input[@type='date'][2]")).sendKeys(WeeklyReportFinalDate);
	 List<WebElement> WeeklyReportInnerAllSec=driver.findElements(By.cssSelector("span[class='text-sm font-medium']"));
	  for(int i=0;i<WeeklyReportInnerAllSec.size();i++)
	  {
		  String WeeklyReportRequiredSection=WeeklyReportInnerAllSec.get(i).getText();
		  if(WeeklyReportRequiredSection.equalsIgnoreCase(ReportInnerSection))
		  {
			  Thread.sleep(2000);
			  driver.findElements(By.cssSelector("span[class='text-sm font-medium']")).get(i).click();
			  break;
		  }
		  
	  }
	  driver.findElement(By.cssSelector("button[type='submit']")).click();
	  Thread.sleep(2000);
	  driver.quit();
	  
	}
	 

}
