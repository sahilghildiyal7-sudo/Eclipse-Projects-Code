import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class AssignmentTable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/#");
		System.out.println(
				"Total number of rows " + driver.findElements(By.cssSelector("table.table-display tr")).size());
		System.out.println(
				"Total number of columns " + driver.findElements(By.cssSelector("table.table-display th")).size());
		List<WebElement> rowData = driver.findElements(By.cssSelector("table.table-display tr"));
		for (int i = 0; i < rowData.size(); i++) {
			String data = rowData.get(i).getText();
			if (data.contains("Learn SQL in Practical")) {
				System.out.println(data);
			}
		}

	}

}
