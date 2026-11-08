
package Alert_and_PopUp;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AlertHandling01 {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();

		try {
			driver.manage().window().maximize();

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

			driver.get("https://the-internet.herokuapp.com/javascript_alerts");

			// -------------------------------
			// 1. Handle JavaScript Alert
			// -------------------------------

			Thread.sleep(2000);

			driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();

			Alert jsAlert = wait.until(ExpectedConditions.alertIsPresent());

			System.out.println("JS Alert: " + jsAlert.getText());

			Thread.sleep(2000);

			jsAlert.accept();

			Thread.sleep(2000);

			WebElement alertResult = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("result")));

			System.out.println("Alert result: " + alertResult.getText());

			// -------------------------------
			// 2. Handle JavaScript Confirm
			// -------------------------------

			Thread.sleep(2000);

			driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();

			Alert jsConfirm = wait.until(ExpectedConditions.alertIsPresent());

			System.out.println("JS Confirm: " + jsConfirm.getText());

			Thread.sleep(2000);

			jsConfirm.accept();

			Thread.sleep(2000);

			WebElement confirmResult = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("result")));

			System.out.println("Confirm result: " + confirmResult.getText());

			// -------------------------------
			// 3. Handle JavaScript Prompt
			// -------------------------------

			Thread.sleep(2000);

			driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();

			Alert jsPrompt = wait.until(ExpectedConditions.alertIsPresent());

			System.out.println("JS Prompt: " + jsPrompt.getText());

			Thread.sleep(2000);

			jsPrompt.sendKeys("Hello Selenium");

			Thread.sleep(2000);

			jsPrompt.accept();

			Thread.sleep(2000);

			WebElement promptResult = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("result")));

			System.out.println("Prompt result: " + promptResult.getText());

			System.out.println("All JavaScript alert tests completed.");

			Thread.sleep(2000);

		} finally {
			driver.quit();
		}
	}
}
