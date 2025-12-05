package Bluecab.Bluecab_web;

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
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AirportBooking {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		String RequiredSection = "Add Booking New";
		
		//Enter user mobile number
		String UserMobileNumber ="9045097652";
		
		ChromeOptions options = new ChromeOptions();
		
		//Enter Airport Booking Type ("Airport To City" , "City To Airport")
		String RequiredAirportBookingType ="Airport To City";
		
		//Enter the drop location key
		String dropKey="K R Puram";
		
		//Enter drop location
		String DropLocation ="K R Puram, Bengaluru, Karnataka, India";
		
		//Booking Date (dd-mm-yy)
		String BookingDate="05-12-2025";
		
		//Important-> Enter booking time in 24 hrs format
		String BookingTime ="16:30";
		
        // For Allowing the Notifications
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("profile.default_content_setting_values.notifications", 1);
        options.setExperimentalOption("prefs", prefs);
		WebDriver driver = new ChromeDriver(options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		driver.get("https://admin.bluecab.in/login");
		driver.manage().window().maximize();
		driver.findElement(By.cssSelector("input[placeholder='Enter mobile or email']")).sendKeys("admin@bluecab.in");
		driver.findElement(By.cssSelector("input[placeholder='Enter your password']")).sendKeys("saurabh62");
		driver.findElement(By.cssSelector("button[type='submit']")).click();
		List<WebElement> AllMenuBarSections=driver.findElements(By.cssSelector("a[class*='flex items-center gap-3 rounded-full  ']"));
		for(int i=0;i<AllMenuBarSections.size();i++)
		{
			String SectionText=AllMenuBarSections.get(i).getText().trim();
			if(SectionText.equalsIgnoreCase(RequiredSection))
			{
				driver.findElements(By.cssSelector("a[class*='flex items-center gap-3 rounded-full  ']")).get(i).click();
				break;
			}
		}
		driver.findElement(By.id("mobile")).sendKeys(UserMobileNumber);
		driver.findElement(By.cssSelector("div[class*='bg-[#2B0071] w-[30px]'] img")).click();
		wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.cssSelector("div[class*='flex relative  ']:nth-child(1)"))));
		driver.findElement(By.cssSelector("div[class*='flex relative  ']:nth-child(1)")).click();
		List<WebElement> AirportBookingTypes=driver.findElements(By.cssSelector("button[class*='px-4 py-2']"));
		for(int i=0;i<AirportBookingTypes.size();i++)
		{
			String RequiredBookingTypeText=AirportBookingTypes.get(i).getText().trim();
			if(RequiredBookingTypeText.equalsIgnoreCase(RequiredAirportBookingType))
			{
				driver.findElements(By.cssSelector("button[class*='px-4 py-2']")).get(i).click();
				break;
			}
		}
		WebElement CountryCodeDropDown=driver.findElement(By.cssSelector("body > div:nth-child(2) > div:nth-child(2) > div:nth-child(2) > div:nth-child(2) > div:nth-child(2) > div:nth-child(1) > div:nth-child(3) > div:nth-child(2) > div:nth-child(1) > select:nth-child(2)"));
		Select dropDown = new Select(CountryCodeDropDown);
		dropDown.selectByIndex(1);
		Thread.sleep(2000);
		WebElement PickupLocation=driver.findElement(By.cssSelector("body > div:nth-child(2) > div:nth-child(2) > div:nth-child(2) > div:nth-child(2) > div:nth-child(2) > div:nth-child(1) > div:nth-child(3) > div:nth-child(3) > div:nth-child(1) > div:nth-child(1) > select:nth-child(2)"));
		Select PickupDropDown = new Select(PickupLocation);
		PickupDropDown.selectByIndex(2);
		driver.findElement(By.id("drop")).sendKeys(dropKey);
		
		Thread.sleep(2000);
		List<WebElement> citiesDrop = driver
				.findElements(By.cssSelector("li[class*='px-3 py-2 hover:bg-gray-100']"));
		for (int i = 0; i < citiesDrop.size(); i++) {
			String city = citiesDrop.get(i).getText();
			if (city.equalsIgnoreCase(DropLocation)) {
				driver.findElements(By.cssSelector("li[class*='px-3 py-2 hover:bg-gray-100']"))
						.get(i).click();
				break;
			}
		}
		driver.findElement(By.id("depart-date")).sendKeys(BookingDate);
		//driver.findElement(By.id("depart-time")).sendKeys(BookingTime);
		//Thread.sleep(2000);
//		JavascriptExecutor js = (JavascriptExecutor) driver;
//		js.executeScript("window.scrollBy(0, 500);");
		
	}

}
