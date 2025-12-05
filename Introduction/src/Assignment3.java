import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Assignment3 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new FirefoxDriver();
		String[] items = { "iphone X", "Samsung Note 8", "Nokia Edge", "Blackberry" };
		ArrayList<String> itemsneeded = new ArrayList<>(Arrays.asList(items));
		WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://rahulshettyacademy.com/loginpagePractise/");
		driver.findElement(By.id("username")).sendKeys("rahulshettyacademy");
		driver.findElement(By.id("password")).sendKeys("learning");
		driver.findElement(By.xpath("//label[@class='customradio'][2]/span[2]")).click();
		// System.out.println(driver.switchTo().alert().getText());
		// driver.switchTo().alert().accept();
		w.until(ExpectedConditions.visibilityOf(driver.findElement(By.id("okayBtn"))));
		driver.findElement(By.id("okayBtn")).click();
		WebElement staticDropdown = driver.findElement(By.cssSelector("select.form-control"));
		Select dropDown = new Select(staticDropdown);
		// driver.findElement(By.cssSelector("select.form-control")).click();
		// Thread.sleep(2000);
		dropDown.selectByIndex(2);
		driver.findElement(By.id("terms")).click();
		driver.findElement(By.id("signInBtn")).click();
		w.until(ExpectedConditions
				.visibilityOfAllElements(driver.findElements(By.xpath("//div[@class='card-body'] //a"))));
		List<WebElement> phone = driver.findElements(By.xpath("//div[@class='card-body'] //a"));
		for (int i = 0; i < phone.size(); i++) {
			String mobile = phone.get(i).getText();
			if (itemsneeded.contains(mobile)) {
				driver.findElements(By.cssSelector("button.btn-info")).get(i).click();

			}
			driver.findElement(By.cssSelector("a.btn-primary")).click();

		}
	}
}
