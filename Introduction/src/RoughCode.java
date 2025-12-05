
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

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

		public class  RoughCode{

			public static void main(String[] args) throws InterruptedException {
				// TODO Auto-generated method stub
				String pickupKey = "k r";
				String dropKey = "kem";
				String pickupLocation = "K R Puram, Bengaluru, Karnataka, India";
				String dropLocation = "Kempegowda International Airport Bengaluru (BLR), Karnataka, India";
				WebDriver driver = new ChromeDriver();
				driver.get("https://bluecab.in/");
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
				List<WebElement> allDates=driver.findElements(By.cssSelector(".flex.gap-3.w-full .flex-1.relative:nth-child(1)"));
				for(int i=0;i<allDates.size();i++)
				{
//					String Date=allDates.get(i).getText();
//					if(Date.equalsIgnoreCase("Wed 12 Nov"))
//					{
//						driver.findElements(By.cssSelector(".flex.gap-3.w-full .flex-1.relative:nth-child(1)")).get(i).click();
//					}
					System.out.println(allDates.get(i).getText());

					
				}

	}
			public void selectRideTime(WebDriver driver, String date, String hour, String minute, String ampm) throws InterruptedException {

			    // ===== DATE =====
			    WebElement datePicker = driver.findElement(By.xpath("(//div[contains(@class,'scroll')])[1]"));
			    datePicker.findElement(By.xpath(".//div[contains(text(),'" + date + "')]")).click();

			    Thread.sleep(500);

			    // ===== HOUR =====
			    WebElement hrPicker = driver.findElement(By.xpath("(//div[contains(@class,'scroll')])[2]"));
			    hrPicker.findElement(By.xpath(".//div[text()='" + hour + "']")).click();

			    Thread.sleep(500);

			    // ===== MINUTE =====
			    WebElement minPicker = driver.findElement(By.xpath("(//div[contains(@class,'scroll')])[3]"));
			    minPicker.findElement(By.xpath(".//div[text()='" + minute + "']")).click();

			    Thread.sleep(500);

			    // ===== AM/PM =====
			    WebElement ampmPicker = driver.findElement(By.xpath("(//div[contains(@class,'scroll')])[4]"));
			    ampmPicker.findElement(By.xpath(".//div[text()='" + ampm + "']")).click();

			    Thread.sleep(500);

			    // ===== Confirm =====
			    driver.findElement(By.xpath("//button[contains(text(),'Confirm')]")).click();
			}


}
