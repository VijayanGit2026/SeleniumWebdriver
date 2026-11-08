package Sel_Commands;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class disableNotification {

	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();

// Step 01 -Create an instance for ChromeOptions class (option).
		ChromeOptions option = new ChromeOptions();
// Step 02 -Add Arguments “--disable-notifications” to disable notification.
		option.addArguments("--disable-notifications");
//Step 03: Pass ChromeOptions instance (option) to ChromeDriver Constructor inside the paranthesis.
		WebDriver driver = new ChromeDriver(option); // pass (option) to avoid Notification.

		driver.get("https://www.redbus.in/");
		Thread.sleep(3000);
		driver.navigate().refresh();

		Thread.sleep(5000);
		driver.close();

	}

}
