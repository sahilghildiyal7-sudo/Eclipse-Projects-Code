import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WindowHandle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		WebDriverWait w = new WebDriverWait(driver,Duration.ofSeconds(5));
		driver.get("https://rahulshettyacademy.com/loginpagePractise/");
		driver.manage().window().maximize();
		driver.findElement(By.cssSelector("a.blinkingText:nth-child(1)")).click();
		//driver.navigate().to("https://rahulshettyacademy.com/documents-request");
		String username=driver.findElement(By.xpath("//a[text()='mentor@rahulshettyacademy.com']")).getText();
		driver.navigate().back();
		driver.findElement(By.id("username")).sendKeys(username);
		driver.findElement(By.id("password")).sendKeys("learning");
		driver.findElement(By.cssSelector("label.customradio:nth-child(2) span.checkmark")).click();
		w.until(ExpectedConditions.visibilityOf(driver.findElement(By.id("okayBtn"))));
		driver.findElement(By.id("okayBtn")).click();
		WebElement staticDropdown = driver.findElement(By.cssSelector("select.form-control"));
		Select dropDown = new Select(staticDropdown);
		// driver.findElement(By.cssSelector("select.form-control")).click();
		// Thread.sleep(2000);
		dropDown.selectByIndex(2);
		driver.findElement(By.id("terms")).click();
		driver.findElement(By.id("signInBtn")).click();
		driver.quit();

	}

}
