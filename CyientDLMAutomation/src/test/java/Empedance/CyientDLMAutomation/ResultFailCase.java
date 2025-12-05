package Empedance.CyientDLMAutomation;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ResultFailCase {

	public static void main(String[] args) throws InterruptedException {
		// Enter the Section name
		// ("ICT","FCT","ATE","JTAG","ESS/HASS","VIBRATION","CABLE TEST","FPT","OTHER")
		String Section = "FPT";

		// Enter the FG number(FG and Board SI Numbers should not be same for different
		// entries in a section)
		String FGNumber = "EH1D062-FG02";

		// Enter the Board SI. Number(FG and Board SI Numbers should not be same for
		// different entries in a section)
		String BoardSiNumber = "boardSlNosthreee";

		// Enter the Date in ("Year-Month-Day") format
		String DebuggedDate = "2025-11-15";

		String WorkOrderNumber = "workOrderNumberTest";
		String NatureOfProblem = "NatureOfProblem";
		String RefDesignator = "RefDesignator";
		String DebuggedBy = "SAHIL";
		String AuthorisedBy = "SAHIL";
		String Remarks = "Enter Remarks";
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
		List<WebElement> LeftMenuBarSections = driver.findElements(By.cssSelector("span[class='z-10']"));
		for (int i = 0; i < LeftMenuBarSections.size(); i++) {
			String RequiredSection = LeftMenuBarSections.get(i).getText().trim();
			if (RequiredSection.equalsIgnoreCase(Section)) {
				driver.findElements(By.cssSelector("span[class='z-10']")).get(i).click();
				break;
			}
		}
		driver.findElement(By.id("fgNo")).sendKeys(FGNumber);
		driver.findElement(By.cssSelector("svg[class*='absolute right-2 bottom-1']")).click();
		WebElement testerDropDown = driver.findElement(By.id("testerNo"));
		Select dropDown = new Select(testerDropDown);
		Thread.sleep(1000);
		dropDown.selectByIndex(1);
		Thread.sleep(1000);
		driver.findElement(By.id("workOrderNo")).sendKeys(WorkOrderNumber);
		Thread.sleep(1000);
		driver.findElement(By.id("boardSlNos")).sendKeys(BoardSiNumber);
		driver.findElement(By.cssSelector("button[class*='p-2 rounded-full bg-brand-main ']")).click();
		WebElement ResultDropDown = driver.findElement(By.id("result"));
		Select dropDown1 = new Select(ResultDropDown);
		dropDown1.selectByIndex(2);
		Thread.sleep(1000);
		WebElement TestedByDropDown = driver.findElement(By.id("testedBy"));
		Select dropDown2 = new Select(TestedByDropDown);
		dropDown2.selectByIndex(2);
		driver.findElement(By.id("natureOfProblem")).sendKeys(NatureOfProblem);
		WebElement RootCauseDropDown = driver.findElement(By.id("rootCause"));
		Select dropDown3 = new Select(RootCauseDropDown);
		Thread.sleep(1000);
		dropDown3.selectByIndex(2);
		driver.findElement(By.id("refDesignator")).sendKeys(RefDesignator);
		WebElement FinalResultDropDown = driver.findElement(By.id("finalResult"));
		Select dropDown4 = new Select(FinalResultDropDown);
		Thread.sleep(1000);
		dropDown4.selectByIndex(2);
		driver.findElement(By.id("debuggedDate")).sendKeys(DebuggedDate);
		driver.findElement(By.id("debuggedBy")).sendKeys(DebuggedBy);
		driver.findElement(By.id("authorisedBy")).sendKeys(AuthorisedBy);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		Thread.sleep(2000);
		js.executeScript("window.scrollBy(0,100)");
		Thread.sleep(2000);
		driver.findElement(By.id("remarks")).sendKeys(Remarks);
		driver.findElement(By.cssSelector("button[type='submit']")).click();
		driver.findElement(By.cssSelector("a[class*='bg-[#505258] hover:bg-brand-main']")).click();
		Thread.sleep(3000);
		driver.quit();

	}

}
