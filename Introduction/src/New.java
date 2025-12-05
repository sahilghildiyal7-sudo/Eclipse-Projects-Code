import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class New {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://mvnrepository.com/");
		driver.findElement(By.id("query")).sendKeys("selenium java");
		driver.findElement(By.cssSelector("input.button")).click();
		WebDriverWait w = new WebDriverWait(driver ,Duration.ofSeconds(8));
		driver.findElement(By.xpath("//a[text()='Selenium Java']")).click();
		driver.findElements(By.cssSelector("a.release")).get(0).click();

	}

}
