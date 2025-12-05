
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrokenLinks {


	public static void main(String[] args) throws MalformedURLException, IOException, URISyntaxException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		String url=driver.findElement(By.cssSelector("a[href*='brokenlink']")).getDomAttribute("href");
		HttpURLConnection connect=(HttpURLConnection)new URI(url).toURL().openConnection();
		connect.setRequestMethod("HEAD");
		connect.connect();
		int responseCode=connect.getResponseCode();
		System.out.println(responseCode+ " Link is broken");
		String url2=driver.findElement(By.cssSelector("a[href*='soapui']")).getDomAttribute("href");
		HttpURLConnection connected=(HttpURLConnection)new URI(url2).toURL().openConnection();
		connected.setRequestMethod("HEAD");
		connected.connect();
		int responseCodeBroken=connected.getResponseCode();
		System.out.println(responseCodeBroken+ " Link is working");
	}

}
