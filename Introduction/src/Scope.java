import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class Scope {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		System.out.println(driver.findElements(By.tagName("a")).size());
		WebElement footer=driver.findElement(By.cssSelector("div[id=gf-BIG]"));
		System.out.println(footer.findElements(By.tagName("a")).size());
		WebElement column=footer.findElement(By.xpath("//tbody/tr/td[1]/ul"));
		System.out.println(column.findElements(By.tagName("a")).size());
		for(int i=1;i<column.findElements(By.tagName("a")).size();i++)
		{
			String clickonlink=Keys.chord(Keys.CONTROL,Keys.ENTER);
			column.findElements(By.tagName("a")).get(i).sendKeys(clickonlink);
		}
		Thread.sleep(5000);
		Set<String> windows=driver.getWindowHandles();
		Iterator<String> id=windows.iterator();
		String parentid=id.next();
		String child1=id.next();
		String child2=id.next();
		String child3=id.next();
		String child4=id.next();
		System.out.println(driver.switchTo().window(child1).getCurrentUrl());
		System.out.println(driver.switchTo().window(child2).getCurrentUrl());
		System.out.println(driver.switchTo().window(child3).getCurrentUrl());
		System.out.println(driver.switchTo().window(child4).getCurrentUrl());
		
		
	}

}
