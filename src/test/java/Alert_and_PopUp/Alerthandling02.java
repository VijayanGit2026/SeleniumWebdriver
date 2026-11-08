
package Alert_and_PopUp;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Alerthandling02 {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();

		try {
			driver.manage().window().maximize();

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

			driver.get("https://the-internet.herokuapp.com/javascript_alerts");

			// --------------------------------
			// 1. Handle Confirm alert - Click OK
			// --------------------------------

			Thread.sleep(2000);

			driver.findElement(By.xpath("//button[@onclick='jsConfirm()']")).click();

			Alert confirmAlertOK = wait.until(ExpectedConditions.alertIsPresent());

			System.out.println("Confirm alert message: " + confirmAlertOK.getText());

			Thread.sleep(2000);

			confirmAlertOK.accept(); // Click OK

			Thread.sleep(2000);

			String okResult = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("result"))).getText();

			System.out.println("OK result: " + okResult);

			if (!okResult.contains("You clicked: Ok")) {
				throw new AssertionError("OK action failed. Result: " + okResult);
			}

			System.out.println("Confirm alert OK clicked successfully.");

			// --------------------------------
			// 2. Handle Confirm alert - Click Cancel
			// --------------------------------

			Thread.sleep(2000);

			driver.findElement(By.xpath("//button[@onclick='jsConfirm()']")).click();

			Alert confirmAlertCancel = wait.until(ExpectedConditions.alertIsPresent());

			System.out.println("Confirm alert message: " + confirmAlertCancel.getText());

			Thread.sleep(2000);

			confirmAlertCancel.dismiss(); // Click Cancel

			Thread.sleep(2000);

			String cancelResult = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("result"))).getText();

			System.out.println("Cancel result: " + cancelResult);

			if (!cancelResult.contains("You clicked: Cancel")) {
				throw new AssertionError("Cancel action failed. Result: " + cancelResult);
			}

			System.out.println("Confirm alert Cancel clicked successfully.");

			Thread.sleep(2000);

			System.out.println("Both OK and Cancel actions completed.");

		} finally {
			driver.quit();
		}
	}
}
