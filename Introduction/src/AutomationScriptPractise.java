import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class AutomationScriptPractise {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ArrayList<String> a = new ArrayList<String>();
		a.add("Sauce Labs Backpack");
		a.add("Sauce Labs Onesie");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();
		ChromeOptions options = new ChromeOptions();
		options.setAcceptInsecureCerts(true);
		Thread.sleep(3000);
		List<WebElement> cartItems=driver.findElements(By.cssSelector(".inventory_item_name "));
		int j=0;
		for(int i=0;i<cartItems.size();i++)
		{
			String item=cartItems.get(i).getText();
			if(a.contains(item))
			{
				driver.findElements(By.cssSelector(".btn")).get(i).click();
				j++;
				if(j==2) {
					break;
				}
					
			}
		}JavascriptExecutor js = (JavascriptExecutor)driver;  
		js.executeScript("window.scrollBy(300,0)");
		driver.findElement(By.cssSelector(".shopping_cart_link")).click();

	}

}
