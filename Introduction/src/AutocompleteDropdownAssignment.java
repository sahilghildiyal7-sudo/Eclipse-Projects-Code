import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutocompleteDropdownAssignment {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		String text="ind";
		String myCountry="India";
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().window().maximize();
		driver.findElement(By.id("autocomplete")).sendKeys(text);
		Thread.sleep(2000);
		List<WebElement> countries=driver.findElements(By.cssSelector("div.ui-menu-item-wrapper"));
		for(int i=0; i<countries.size(); i++)
		{
			String text2=countries.get(i).getText();
			if(text2.equalsIgnoreCase(myCountry))
			{
				driver.findElements(By.cssSelector("div.ui-menu-item-wrapper")).get(i).click();
			}
		}

	}

}
