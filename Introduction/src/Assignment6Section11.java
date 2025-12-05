import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Assignment6Section11 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().window().maximize();
		// Clicking checkbox options2
		driver.findElement(By.id("checkBoxOption2")).click();
		// GetText of selected checkbox field
		String text = driver.findElement(By.cssSelector("label[for='benz']")).getText();
		System.out.println(text);
		// Selecting options2 on dropdown using (variable)
		WebElement dropDownLocation = driver.findElement(By.id("dropdown-class-example"));
		Select staticDropDown = new Select(dropDownLocation);
		staticDropDown.selectByContainsVisibleText(text);
		driver.findElement(By.id("name")).sendKeys(text);
		driver.findElement(By.id("alertbtn")).click();
		// GetText of alert
		System.out.println(driver.switchTo().alert().getText());
		// Accept alert
		driver.switchTo().alert().accept();

	}
	
}
