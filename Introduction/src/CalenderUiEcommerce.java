import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CalenderUiEcommerce {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		String month="6";
		String date="15";
		String year="2027";
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
		driver.findElement(By.xpath("//a[text()='Top Deals']")).click();
		Thread.sleep(3000);
		driver.findElement(By.cssSelector("button[class*='react-date-picker']:nth-child(3) svg")).click();
		
		

	}

}
