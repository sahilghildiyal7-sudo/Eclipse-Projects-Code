import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class LiveDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stube
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//span[text()='Veg/fruit name']")).click();
		List<WebElement> elementList=driver.findElements(By.cssSelector("tbody tr td:nth-child(1)"));
		List<String> newList=elementList.stream().map(s->s.getText()).collect(Collectors.toList());
		List<String> sortedList=newList.stream().sorted().collect(Collectors.toList());
		System.out.println(newList);
		System.out.println(sortedList);
		Assert.assertTrue(newList.equals(sortedList));
		//Get price of beans
		//Logic->Take (elementsList)->stream()->filter(s->s.getText().ignoreCase/.contains),cutom method->For(retrive price of veggie)
		List<String> price;
		do {
			List<WebElement> rows=driver.findElements(By.cssSelector("tbody tr td:nth-child(1)"));
		 price=rows.stream().filter(s->s.getText().equalsIgnoreCase("Rice")).map(s->vegiePrice(s)).collect(Collectors.toList());
		price.forEach(a->System.out.println(a));
		if(price.size()<1)
		{
		driver.findElement(By.cssSelector("a[aria-label='Next']")).click();	
		}
		}while(price.size()<1);
		

	}
	public static String vegiePrice(WebElement s)
	{
		String pricevalue=s.findElement(By.xpath("following-sibling::td[1]")).getText();
		
		return pricevalue;
	}

}
