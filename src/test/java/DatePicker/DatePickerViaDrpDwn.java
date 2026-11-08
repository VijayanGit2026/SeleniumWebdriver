package DatePicker;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DatePickerViaDrpDwn {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();
		driver.get("https://www.dummyticket.com/dummy-ticket-for-visa-application/");

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.findElement(By.xpath("//input[@id='dob']")).click(); // opens the date picker

		// 1. Month Selection
		Select monthDrop = new Select(driver.findElement(By.xpath("//select[@class='ui-datepicker-month']")));
		monthDrop.selectByVisibleText("Jul");

		// 2. Year Selection
		Select yearDrop = new Select(driver.findElement(By.xpath("//select[@class='ui-datepicker-year']")));
		yearDrop.selectByVisibleText("1997");

		// 3. Date Selection
		String date = "12";

		List<WebElement> alldates = driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//td"));
		for (WebElement ele : alldates) {
			String dt = ele.getText();
			if (dt.equals(date)) {
				ele.click();
				break;
			}

		}

	}

}
