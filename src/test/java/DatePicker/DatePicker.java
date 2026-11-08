package DatePicker;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DatePicker {

	public static void main(String[] args) throws Throwable {

		System.setProperty("webdriver.chrome.driver",
				"C:\\Testing Softwares\\Browser Drivers\\Chrome\\chromedriver_win32\\chromedriver.exe");

		ChromeOptions options = new ChromeOptions();
		WebDriver driver = new ChromeDriver(options);

		driver.get("https://www.redbus.in/");
		//driver.navigate().refresh();
		driver.manage().window().maximize();

		options.addArguments("--disable-notifications");
		Thread.sleep(2000);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		

		driver.findElement(By.xpath("//i[contains(@class,'sc-cSHVUG NyvQv')]")).click();

		String date = "12";
		String month = "July";
		String year = "2023";

		// 1. Month & Year Selection
		while (true) {
			String monthyear = driver.findElement(By.className("monthTitle")).getText();
			String[] arr = monthyear.split(" ");
			String mon = arr[0];
			String yr = arr[1];

			if (mon.equalsIgnoreCase(month) && yr.equals(year))
				break;

			else
				driver.findElement(By.xpath("//button[normalize-space()='>']")).click();
		}

		// 2. Date Selection
		List<WebElement> alldates = driver.findElements(By.xpath("//table[@class='rb-monthTable first last']//td"));

		for (WebElement ele : alldates) {
			String dt = ele.getText();
			if (dt.equals(date)) {
				ele.click();
				break;
			}
		}

		driver.quit();
	}

}
