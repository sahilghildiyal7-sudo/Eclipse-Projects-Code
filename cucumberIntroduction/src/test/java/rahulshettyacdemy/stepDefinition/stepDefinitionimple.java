package rahulshettyacdemy.stepDefinition;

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

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class stepDefinitionimple {
	WebDriver driver = new ChromeDriver();
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
	 //ArrayList<String> a = new ArrayList<String>();
		//a.add("ZARA COAT 3");
	
	@Given("I landed on ecommerce website page")
	public void I_landed_on_ecommerce_website_page()
	{
		//code
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	 @Given ("^Logged in with username (.+) and password (.+)$")
	 public void Logged_in_with_username_and_password(String username,String password)
	 {
		 driver.findElement(By.id("userEmail")).sendKeys(username);
			driver.findElement(By.id("userPassword")).sendKeys(password);
			driver.findElement(By.id("login")).click();
		 
	 }
	 
	 @When ("^i add product (.+) in cart$")
	 public void i_add_product_in_cart(String productname) throws InterruptedException
	 {
		 ArrayList<String> a = new ArrayList<String>();
			a.add(productname);
		 List<WebElement> items=driver.findElements(By.xpath("//section[2]/div[1]/div[2]/div/div/div/h5/b"));
			for(int i=0; i<items.size(); i++)
			{
				String itemname=items.get(i).getText();
			  if(a.contains(itemname))
			  {
				  driver.findElements(By.xpath("//button[2]")).get(i).click();
				  Thread.sleep(3000);
				  break;
			  }
			}
		
	 }
	 
	 @And("^Checkout (.+) and submit the order$")
	 public void Checkout_and_submit_the_orders(String productname)
	 {
		 
		 driver.findElement(By.xpath("//nav/ul/li[4]")).click();
			List<WebElement> cartprod=driver.findElements(By.xpath("//div[@class='cart']//div[@class='cartSection']/h3"));
			boolean Flag=cartprod.stream().anyMatch(s->s.getText().equalsIgnoreCase(productname));
			Assert.assertTrue(Flag);
			JavascriptExecutor js = (JavascriptExecutor)driver;  
			js.executeScript("window.scrollBy(0,500)");
			wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//button[text()='Checkout']"))));
			driver.findElement(By.xpath("//button[text()='Checkout']")).click();
			js.executeScript("window.scroll(0,300)");
			Actions act = new Actions(driver);
			act.sendKeys(driver.findElement(By.cssSelector("input[placeholder='Select Country']")),"india").build().perform();
			wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.cssSelector("button[class*='ta-item']:nth-of-type(2)"))));
			driver.findElement(By.cssSelector("button[class*='ta-item']:nth-of-type(2)")).click();
			driver.findElement(By.cssSelector(".action__submit")).click();
	 }
	 
	 @Then ("{string} message shown on confirmation page")
     public void message_shown_on_confirmation_page(String string)
     {
		 String ConfirmationText=driver.findElement(By.cssSelector(".hero-primary")).getText();
			Assert.assertEquals(string,ConfirmationText );
			driver.quit();
     }
}
