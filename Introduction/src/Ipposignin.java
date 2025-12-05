import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Ipposignin {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		WebDriverWait w = new WebDriverWait(driver,Duration.ofSeconds(10));
		driver.get("https://beta.ippo.co/");
		Thread.sleep(3000);
		driver.findElement(By.cssSelector("img[alt='profile-icon']")).click();
		driver.findElement(By.xpath("//p[text()='Login with email and password']")).click();
		driver.findElement(By.cssSelector("input[placeholder='Email or Mobile']")).sendKeys("saurabhkmr606@gmail.com");
		Thread.sleep(3000);
		driver.findElement(By.cssSelector("input[placeholder='Password']")).sendKeys("saurabh62");
		driver.findElement(By.cssSelector("button[type='submit']")).click();
//		Thread.sleep(5);
//		driver.findElement(By.cssSelector("img[alt='AC Services']")).click();
	

	}

}
