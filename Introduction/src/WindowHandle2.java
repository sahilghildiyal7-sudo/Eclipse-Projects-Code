import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WindowHandle2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		WebDriverWait w = new WebDriverWait(driver,Duration.ofSeconds(5));
		driver.get("https://rahulshettyacademy.com/loginpagePractise/");
		driver.findElement(By.cssSelector("a.blinkingText:nth-child(1)")).click();
		Set<String> windows = driver.getWindowHandles(); //[parentid,childid]
		Iterator<String> id=windows.iterator();
		String parentId=id.next();
		String childId=id.next();
		driver.switchTo().window(childId);
		String text=driver.findElement(By.cssSelector("p.im-para.red")).getText();
		String[] splitedText=text.split("at");
		String secsplitedText=splitedText[1];
		String[] thirdSplitedText=secsplitedText.split("with");
		String emailid=thirdSplitedText[0].trim();
		System.out.println(emailid);
		driver.switchTo().window(parentId);
		driver.findElement(By.id("username")).sendKeys(emailid);
		//String username=driver.findElement(By.xpath("//a[text()='mentor@rahulshettyacademy.com']")).getText();
		
		
		

	}

}
