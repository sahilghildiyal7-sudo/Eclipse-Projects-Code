package Empedance.IPPO;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class EssentialsBookings {

	public static void main(String[] args) throws InterruptedException {
		
		//Choose your Booking type (AC Services ,Electrical Services ,Plumbing Services)
		String RequiredBooking="AC Services";
		
		//Choose your Required service type as per Required booking you choose ("Ac water leaking service","Hourly Services","Drainage related services")
		
		String RequiredServiceType="Ac water leaking service";
		
		//Enter the instructions
		String Instruction = "For Testing Purpose";
		
		ChromeOptions options = new ChromeOptions();
		//options.addArguments("--incognito");           // optional: makes Chrome incognito
		WebDriver driver = new ChromeDriver(options);
		driver.get("https://beta.ippo.co/");
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.cssSelector("span[class*='ml-2 px-2.5 py-1 bg-gradient-to-r ']"))));
		driver.findElement(By.cssSelector("img[alt='profile-icon']")).click();
		driver.findElement(By.cssSelector("p[class*='text-xs opacity-50 ']")).click();
		driver.findElement(By.cssSelector("input[placeholder='Email or Mobile']")).sendKeys("saurabhkmr606@gmail.com");
		driver.findElement(By.cssSelector("input[placeholder='Password']")).sendKeys("saurabh62");
		driver.findElement(By.cssSelector("button[type='submit']")).click();
		wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.cssSelector("img[alt='Essentials']"))));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,300)");
		Thread.sleep(3000);
		List<WebElement> AllBookings=driver.findElements(By.cssSelector("h3[class*='text-base font-semibold ']"));
	    for(int i=0;i<AllBookings.size();i++)
	    {
	    	String Booking=AllBookings.get(i).getText().trim();
	    	if(Booking.equalsIgnoreCase(RequiredBooking))
	    	{
	    		driver.findElements(By.cssSelector("h3[class*='text-base font-semibold ']")).get(i).click();
	    		break;
	    	}
	    }
	    Thread.sleep(5000);
	   List<WebElement> RequiredServiceAllTypes=driver.findElements(By.cssSelector("h3[class*='text-xl font-manraope ']"));
	   for(int i=0;i<RequiredServiceAllTypes.size();i++)
	   {
		   String RequiredServiceTypeText=RequiredServiceAllTypes.get(i).getText().trim();
		   if(RequiredServiceTypeText.equalsIgnoreCase(RequiredServiceType))
		   {
			   driver.findElements(By.cssSelector("div[class*='rounded-10 border-primary-400 border']")).get(i).click();
			   break;
		   }
	   }
	   // //button[text()='ADD']
	   js.executeScript("window.scrollBy(0,50)");
	   Thread.sleep(5000);
	   driver.findElement(By.xpath("(//button[contains(@class,'px-4')][normalize-space()='ADD'])[1]")).click();
	   driver.findElement(By.xpath("(//button[contains(@class,'px-4')][normalize-space()='ADD'])[2]")).click();
	   wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//a[text()='Proceed']"))));
	   driver.findElement(By.xpath("//a[text()='Proceed']")).click();
	   Thread.sleep(3000);
	   driver.findElement(By.cssSelector("button[class*='w-full py-3 text-white font-semibold ']")).click();
	   Thread.sleep(3000);
	   js.executeScript("document.querySelector('div.h-full.overflow-y-auto.bg-white.no-scrollbar').scrollTop=5000");
	   driver.findElement(By.xpath("//button[text()='CONTINUE TO CHECKOUT']")).click();
	   //driver.findElement(By.cssSelector("button[class*='w-full py-3 bg-[#76B858] text-white']")).click();
	   //Thread.sleep(2000);
	   //driver.findElement(By.cssSelector(".text-sm.font-medium")).sendKeys("C:\\Users\\my pc\\Pictures\\Screenshots\\Screenshot (412).png");
	   driver.findElement(By.cssSelector("button[class*='w-full py-3 border-[#76B858] border']")).click();
	   driver.findElement(By.cssSelector("button[class*='w-full py-3 bg-[#76B858]']")).click();
	   driver.findElement(By.cssSelector("textarea[placeholder='Enter your instruction here...']")).sendKeys(Instruction);
	   driver.findElement(By.cssSelector("button[class*='flex-1 bg-primary-400']")).click();
	   js.executeScript("window.scrollBy(0,50)");
	   driver.findElement(By.cssSelector("button[class*='w-full py-3 bg-[#76B858] ']")).click();
	   Thread.sleep(5000);
	   driver.quit();
	   
	   


	}

}
