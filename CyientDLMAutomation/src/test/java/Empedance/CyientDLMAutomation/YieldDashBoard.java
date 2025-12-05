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

public class YieldDashBoard {

	public static void main(String[] args) throws InterruptedException {
		//For Yield DashBoard Section 
		String Section = "Yield Dashboard";
		
		//Enter Customer Name
		String CustomerName="Collins Aerospace";
		
		//Enter FG Number
     	String FGNumber = "EH1D062-FG02";
     	
		String YieldDashInnerSection ="FCT";
		
		// Enter the Initial Date format should be in (day-month-year)
		String InitialDate = "16-11-2025";
		
		// Enter the final Date format should be in (day-month-year)
		String FinalDate ="20-11-2025";
		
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
	  driver.findElement(By.xpath("//label[text()='Date Range']/following::input[@type='date'][1]")).sendKeys(InitialDate);
	  driver.findElement(By.xpath("//label[text()='Date Range']/following::input[@type='date'][2]")).sendKeys(FinalDate);
	  driver.findElement(By.cssSelector("input[placeholder='Enter Customer Name']")).sendKeys(CustomerName);
	  driver.findElement(By.cssSelector("input[placeholder='Enter FG No']")).sendKeys(FGNumber);
	  List<WebElement> YieldDashInnerAllSec=driver.findElements(By.cssSelector("span[class='text-sm font-medium']"));
	  for(int i=0;i<YieldDashInnerAllSec.size();i++)
	  {
		  String InnerRequiredSection=YieldDashInnerAllSec.get(i).getText();
		  if(InnerRequiredSection.equalsIgnoreCase(YieldDashInnerSection))
		  {
			  driver.findElements(By.cssSelector("span[class='text-sm font-medium']")).get(i).click();
			  break;
		  }
		  
	  }
	  driver.findElement(By.cssSelector("button[type='submit']")).click();
	  Thread.sleep(3000);
	  driver.quit();
	}

}
