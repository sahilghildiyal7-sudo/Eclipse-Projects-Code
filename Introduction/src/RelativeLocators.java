import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.openqa.selenium.support.locators.RelativeLocator.*;

import org.openqa.selenium.By;

public class RelativeLocators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/angularpractice/");
		//WebElement radiobtn=driver.findElement(By.id("inlineRadio1"));
		//System.out.println(driver.findElement(with(By.tagName("label")).toRightOf(radiobtn)).getText());
		WebElement name=driver.findElement(By.xpath("//form/div[1]/input"));
		System.out.println(driver.findElement(with(By.tagName("label")).above(name)).getText());
		WebElement radio=driver.findElement(By.id("inlineRadio2"));
		System.out.println(driver.findElement(with(By.tagName("label")).toRightOf(radio)).getText());
		WebElement text2=driver.findElement(By.xpath("//label[text()='Employed']"));
		driver.findElement(with(By.tagName("input")).toLeftOf(text2)).click();
		//WebElement dob=driver.findElement(By.xpath("//label[text()='Date of Birth']"));
		//driver.findElement(with(By.tagName("input")).below(dob)).sendKeys("17-02-2004");
         WebElement dob=driver.findElement(By.cssSelector("input[name='bday']"));
         driver.findElement(with(By.tagName("input")).below(dob)).click();
	}

}
