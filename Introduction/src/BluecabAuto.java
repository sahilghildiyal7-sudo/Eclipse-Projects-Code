import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class BluecabAuto {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		String pickupKey = "Yela";
		String dropKey = "kem";
		String pickupLocation = "Yelahanka, Bengaluru, Karnataka, India";
		String dropLocation = "Kempegowda International Airport Bengaluru (BLR), Karnataka, India";
		WebDriver driver = new ChromeDriver();
		driver.get("http://64.227.131.200:5002/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		Thread.sleep(2000);
		js.executeScript("window.scrollBy(0,200)");
		driver.findElement(By.cssSelector("input[placeholder='Enter pickup location']")).sendKeys(pickupKey);
		Thread.sleep(2000);
		List<WebElement> citiesPickup = driver
				.findElements(By.cssSelector("li[class='px-4 py-2 text-sm hover:scale-95 cursor-pointer']"));
		for (int i = 0; i < citiesPickup.size(); i++) {
			String city = citiesPickup.get(i).getText();
			if (city.equalsIgnoreCase(pickupLocation)) {
				driver.findElements(By.cssSelector("li[class='px-4 py-2 text-sm hover:scale-95 cursor-pointer']"))
						.get(i).click();
				break;
			}
		}
		driver.findElement(By.cssSelector("input[placeholder='Enter drop location']")).sendKeys(dropKey);
		Thread.sleep(2000);
		List<WebElement> citiesDrop = driver
				.findElements(By.cssSelector("li[class='px-4 py-2 text-sm hover:scale-95 cursor-pointer']"));
		for (int i = 0; i < citiesDrop.size(); i++) {
			String city2 = citiesDrop.get(i).getText();
			if (city2.equalsIgnoreCase(dropLocation)) {
				driver.findElements(By.cssSelector("li[class='px-4 py-2 text-sm hover:scale-95 cursor-pointer']"))
						.get(i).click();
				break;
			}
		}
		driver.findElement(By.xpath("//button[text()='Schedule Ride']")).click();
		Thread.sleep(3000);
		driver.findElement(By.cssSelector(".object-contain")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//button[text()='Confirm']")).click();
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("input[placeholder='Mobile number']")).sendKeys("9045097652");
		driver.findElement(By.xpath("//button[text()='Continue']")).click();
		driver.findElement(By.id("otp-0")).sendKeys("2");
		driver.findElement(By.id("otp-1")).sendKeys("0");
		driver.findElement(By.id("otp-2")).sendKeys("2");
		driver.findElement(By.id("otp-3")).sendKeys("5");
		driver.findElement(By.cssSelector("button[type='submit']")).click();
		Actions a = new Actions(driver);
		a.moveToElement(driver.findElement(By.cssSelector("span[class*='text-[24px] ']"))).doubleClick().build()
				.perform();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[text()='Confirm']")).click();
		driver.findElement(By.cssSelector("button[class*='bg-brandPrimary-900 cursor-pointer px-7']")).click();
		Thread.sleep(2000);
		String bookingConfirmMessage = driver.findElement(By.cssSelector("span[class='text-neutral-800 text-3xl font-semibold']")).getText();
		Assert.assertEquals(bookingConfirmMessage, "Thank you for reserving the ride !");
		driver.findElement(By.cssSelector("div[class*='bg-white rounded-full']")).click();
		driver.quit();

	}

}
