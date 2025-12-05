package rahulshettyacademy.tests;

import java.time.Duration;
import java.util.ArrayList;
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

import rahulshettyacademy.pageObjects.LandingPage;

public class StandAloneTest2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ArrayList<String> a = new ArrayList<String>();
		a.add("ZARA COAT 3");
    	a.add("ADIDAS ORIGINAL");
		WebDriver driver = new ChromeDriver();
		//driver.get("https://rahulshettyacademy.com/client/#/auth/login");
		LandingPage landing= new LandingPage(driver);
		landing.GoTo();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
//		driver.findElement(By.id("userEmail")).sendKeys("sahilghildiyal7@gmail.com");
//		driver.findElement(By.id("userPassword")).sendKeys("Sahil@1234");
//		driver.findElement(By.id("login")).click();
		landing.LoginApplication("sahilghildiyal7@gmail.com","Sahil@1234");
		List<WebElement> items=driver.findElements(By.xpath("//section[2]/div[1]/div[2]/div/div/div/h5/b"));
		for(int i=0; i<items.size(); i++)
		{
			String itemname=items.get(i).getText();
		  if(a.contains(itemname))
		  {
			  driver.findElements(By.xpath("//button[2]")).get(i).click();
			  Thread.sleep(3000);
		  }
		}
		driver.findElement(By.xpath("//nav/ul/li[4]")).click();
		List<WebElement> cartprod=driver.findElements(By.xpath("//div[@class='cart']//div[@class='cartSection']/h3"));
		boolean Flag=cartprod.stream().anyMatch(s->s.getText().equalsIgnoreCase("ZARA COAT 3"));
		boolean Flag2=cartprod.stream().anyMatch(s->s.getText().equalsIgnoreCase("ADIDAS ORIGINAL"));
		JavascriptExecutor js = (JavascriptExecutor)driver;  
		js.executeScript("window.scrollBy(0,500)");
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//button[text()='Checkout']"))));
		driver.findElement(By.xpath("//button[text()='Checkout']")).click();
		js.executeScript("window.scroll(0,300)");
	 //driver.findElement(By.cssSelector("input[placeholder='Select Country']")).sendKeys("ind");
     //List<WebElement> countries=driver.findElements(By.cssSelector(".ta-item.list-group-item"));
		Actions act = new Actions(driver);
		act.sendKeys(driver.findElement(By.cssSelector("input[placeholder='Select Country']")),"india").build().perform();
		wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.cssSelector("button[class*='ta-item']:nth-of-type(2)"))));
		driver.findElement(By.cssSelector("button[class*='ta-item']:nth-of-type(2)")).click();
		driver.findElement(By.cssSelector(".action__submit")).click();
		String ConfirmationText=driver.findElement(By.cssSelector(".hero-primary")).getText();
		Assert.assertEquals("THANKYOU FOR THE ORDER.",ConfirmationText );
		driver.quit();
		

	}

}
