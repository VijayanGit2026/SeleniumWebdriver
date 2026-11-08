package Sel_Commands;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import JavaScriptExecuter.GenerateAlertJSE;
import io.github.bonigarcia.wdm.WebDriverManager;

public class GenerateAlertJSE_Command {

	@SuppressWarnings("unused")
	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("https://www.facebook.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		// To PopUp Own Alert

		JavascriptExecutor obj = (JavascriptExecutor) driver;

		GenerateAlertJSE.generateAlert(driver, "Iam custom Alert");

	}

}
