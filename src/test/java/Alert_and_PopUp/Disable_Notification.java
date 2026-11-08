package Alert_and_PopUp;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Disable_Notification {

	public static void main(String[] args) throws InterruptedException {

		// Configure Chrome before starting the browser
		ChromeOptions options = new ChromeOptions();

		// Disable browser notification popups
		options.addArguments("--disable-notifications");

		WebDriver driver = new ChromeDriver(options);

		try {
			driver.manage().window().maximize();

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

			driver.get("https://www.bennish.net/web-notifications.html");

			Thread.sleep(2000);

			// Click the Authorize button
			wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Authorize']")))
					.click();

			Thread.sleep(2000);

			System.out.println("Notification is disabled.");

			Thread.sleep(5000);

		} finally {
			// Close browser even if an exception occurs
			driver.quit();
		}
	}
}
