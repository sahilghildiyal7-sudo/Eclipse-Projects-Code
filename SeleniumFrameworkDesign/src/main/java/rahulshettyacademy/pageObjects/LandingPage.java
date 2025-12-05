package rahulshettyacademy.pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulshettyacademy.AbstractComponents.AbstractComponent;

public class LandingPage extends AbstractComponent {
	
	WebDriver driver;
	public LandingPage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver,this );
		}

	//WebElement UserEmail=driver.findElement(By.id("userEmail"));
	@FindBy(id="userEmail")
	WebElement UserEmail;
	
	@FindBy(id="userPassword")
	WebElement UserPassword;
	
	@FindBy(id="login")
	WebElement submit;
	
	public void LoginApplication(String email, String password)
	{
		UserEmail.sendKeys();
		UserPassword.sendKeys();
		submit.click();
	}
	public void GoTo()
	{
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
	}

}
