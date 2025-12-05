package rahulshettyacademy.tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class StandAloneTest {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.cssSelector("p.login-wrapper-footer-text")).click();
		driver.findElement(By.id("firstName")).sendKeys("Sahil");
		driver.findElement(By.id("lastName")).sendKeys("Ghildiyal");
		driver.findElement(By.id("userEmail")).sendKeys("sahilghildiyal7@gmail.com");
		driver.findElement(By.id("userMobile")).sendKeys("9045097652");
		WebElement staticDropdown=driver.findElement(By.cssSelector("select[formcontrolname='occupation']"));
		Select dropDown = new Select(staticDropdown);
		dropDown.selectByIndex(3);
		driver.findElement(By.cssSelector("input[value='Male']")).click();
		driver.findElement(By.id("userPassword")).sendKeys("Sahil@1234");
		driver.findElement(By.id("confirmPassword")).sendKeys("Sahil@1234");
		driver.findElement(By.cssSelector("div[class='col-md-1'] input")).click();
		driver.findElement(By.id("login")).click();

	}

}
