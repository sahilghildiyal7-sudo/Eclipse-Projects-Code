import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavascriptExecutorDemo {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stubb
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		JavascriptExecutor js = (JavascriptExecutor)driver;  
		js.executeScript("window.scrollBy(0,500)");
		Thread.sleep(3000);
		//js.executeScript("document.querySelector('div.tableFixHead').scrollTop=5000");
		js.executeScript("document.querySelector('div.tableFixHead').scrollTop=5000");

	}

}
