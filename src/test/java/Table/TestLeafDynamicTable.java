package Table;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TestLeafDynamicTable {

	public static void main(String[] args) throws Throwable {
		WebDriverManager.chromedriver().setup();
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--remote-allow-origins=*");
		WebDriver driver = new ChromeDriver(options);

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();

		driver.get("https://www.leafground.com/table.xhtml;jsessionid=node01s4dhc2z9e3el97kdcm21vq1q148871.node0");

		// Columns
		List<WebElement> columns = driver.findElements(By.xpath("//thead[@id=\"form:j_idt89_head\"]//th"));
		System.out.println("Total numbers of Columns: " + columns.size());
		for (WebElement coloumnContents : columns) {
			System.out.print(coloumnContents.getText() + " ");
		}
		System.out.println("\n");
		// Rows
		List<WebElement> rows = driver.findElements(By.xpath("//tbody[@id=\"form:j_idt89_data\"]//tr"));
		System.out.println("Total numbers of Rows: " + rows.size());
		for (WebElement rowContents : rows) {
			System.out.println(rowContents.getText());
		}
		System.out.println("\n");
		int row = 3;
		int column = 3;
	
		WebElement cell = driver
				.findElement(By.xpath("//tbody[@id=\"form:j_idt89_data\"]//tr[" + row + "]/td[" + column + "]"));

	
		String cellText = cell.getText();

	
		System.out.println("Cell at row " + row + ", column " + column + ": " + cellText);

		Thread.sleep(5000);
		driver.quit();

	}

}
