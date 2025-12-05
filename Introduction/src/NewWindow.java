import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class NewWindow {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/angularpractice/");
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://rahulshettyacademy.com/#/index");
		Set<String> windows=driver.getWindowHandles();
		Iterator<String> id=windows.iterator();
		String parentid=id.next();
		String childid=id.next();
		driver.switchTo().window(childid);
		String coursename=driver.findElements(By.cssSelector("a[href*='https://courses.rahulshettyacademy.com/p']")).get(1).getText();
		driver.switchTo().window(parentid);
		driver.findElement(By.cssSelector("input[name='name']:nth-child(2)")).sendKeys(coursename);
		File src=driver.findElement(By.cssSelector("input[name='name']:nth-child(2)")).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(src, new File("C:\\Users\\my pc\\Pictures\\Screenshots\\webelement.png"));
		System.out.println(driver.findElement(By.cssSelector("input[name='name']:nth-child(2)")).getRect().getDimension().getHeight());
		System.out.println(driver.findElement(By.cssSelector("input[name='name']:nth-child(2)")).getRect().getDimension().getWidth());
		//File src=((TakesScreenshot)driver).getscreenshotAs(OutputType.FILE);

	}

	
}
