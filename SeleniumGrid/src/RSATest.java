import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;

import org.openqa.selenium.Platform;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;

public class RSATest {
	
	@Test
	public void grid() throws MalformedURLException, URISyntaxException
	{
		DesiredCapabilities cap = new DesiredCapabilities();
			cap.setBrowserName("chrome");
			cap.setPlatform(Platform.WIN10);
		WebDriver driver = new RemoteWebDriver(new URI("http://192.168.29.37:4444").toURL(),cap);
		driver.get("https://www.google.com/");
		System.out.println(driver.getTitle());
		driver.close();
		}

}
