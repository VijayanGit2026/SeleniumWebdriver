package Table;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Static_WebTable {
//1. How many rows in a table ?
//2. How many columns in a table ?
//3. Retrieve the specific row data.
//4. Retrieve the specific column data.
//5. Retrieve all the data from the table.
//6. Print position and office of Jonas Alexander.

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://qavbox.github.io/demo/webtable/");

		// 1. How many rows in a table ?
		List<WebElement> rows = driver.findElements(By.xpath("//table[@id='table02']/tbody/tr"));
		System.out.println("Total number of rows in a Table: " + rows.size());

		// 2. How many columns in a table ?
		List<WebElement> columns = driver.findElements(By.xpath("//table[@id='table02']//thead//th"));
		System.out.println("Total number of coloumns in a Table: " + columns.size());

		// 3. Retrieve the specific row data.
		WebElement specificRow = driver.findElement(By.xpath("//table[@id='table02']//tr[51]/td[1]"));
		System.out.println("Specific Row in a Table: " + specificRow.getText());

		// 4. Retrieve the specific column data.
		WebElement specificColoumn = driver
				.findElement(By.xpath("//body[1]/form[1]/fieldset[1]/div[1]/div[1]/table[1]/tbody[1]/tr[11]/td[3]"));
		System.out.println("Specific Coloumn in a Table: " + specificColoumn.getText());

		// 5. Retrieve all the data from the table.
		System.out.println("All the data's from the table: ");
		for (int r = 1; r <= rows.size(); r++) {
			for (int c = 1; c <= columns.size(); c++) {
				String data = driver.findElement(By.xpath("//table[@id='table02']//tr[" + r + "]/td[" + c + "]"))
						.getText();
				System.out.print(data + "      "); // remove println
			}
			System.out.println();
		}

		// 6. Print position and office of Jonas Alexander.
		System.out.println("~~~Print position and office of Jonas Alexander~~~");

		for (int r = 1; r <= rows.size(); r++) {

			String name = driver.findElement(By.xpath("//table[@id='table02']//tr[" + r + "]/td[1]")).getText();

			if (name.equals("Jonas Alexander")) {

				String position = driver.findElement(By.xpath("//table[@id='table02']//tr[" + r + "]/td[2]")).getText();
				String office = driver.findElement(By.xpath("//table[@id='table02']//tr[" + r + "]/td[3]")).getText();
				System.out.println(name + " " + position + " " + office);
			}

		}



	}

}
