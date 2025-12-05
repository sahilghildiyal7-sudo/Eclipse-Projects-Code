import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

public class PractiseBrokenLinks {

	public static void main(String[] args) throws MalformedURLException, IOException, URISyntaxException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		WebElement footer = driver.findElement(By.id("gf-BIG"));
		List<WebElement> links = footer.findElements(By.cssSelector("div[id='gf-BIG'] a"));
		SoftAssert a = new SoftAssert();
		for (int i = 0; i < links.size(); i++) {
			String url = links.get(i).getAttribute("href");

			{
				HttpURLConnection connect = (HttpURLConnection) new URL(url).openConnection();
				connect.setRequestMethod("HEAD");
				connect.connect();
				int responseCode = connect.getResponseCode();
				System.out.println(responseCode);
				a.assertFalse(responseCode > 400, links.get(i).getText() + " Link is broken");
			}

		}
		driver.quit();
		a.assertAll();

	}
}
