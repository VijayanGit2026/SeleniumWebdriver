package Alert_and_PopUp;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AuthenticatedPopUp {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();

		try {
			driver.manage().window().maximize();

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

			// Username and password
			String username = "admin";
			String password = "admin";

			// Authentication URL
			//https://admin:admin@the-internet.herokuapp.com/basic_auth
			String authUrl = "https://" + username + ":" + password + "@the-internet.herokuapp.com/basic_auth";

			// Open the page with credentials
			driver.get(authUrl);

			Thread.sleep(2000);

			// Verify authentication success
			WebElement successMessage = wait
					.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#content p")));

			String actualMessage = successMessage.getText();

			System.out.println("Authentication message: " + actualMessage);

			if (!actualMessage.contains("Congratulations! You must have the proper credentials")) {
				throw new AssertionError("Authentication was unsuccessful.");
			}

			System.out.println("Authentication pop-up handled successfully.");

			Thread.sleep(2000);

		} finally {
			driver.quit();
		}
	}
}
