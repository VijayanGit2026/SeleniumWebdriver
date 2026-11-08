package Basics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

// navigate.to, navigate.back, navigate.forward, navigate.refresh.

public class SelMethods03 {

	public static void main(String[] args) throws Exception {

		// Updated ChromeDriver location
		System.setProperty("webdriver.chrome.driver",
				"D:\\Automation\\WebDrivers\\ChromeDriver\\chromedriver-win64\\chromedriver.exe");

		WebDriver driver = new ChromeDriver();

		try {
			driver.manage().window().maximize();

			// Open Facebook
			driver.get("https://www.facebook.com");

			Thread.sleep(2000);

			// We can pass String as a parameter.
			driver.navigate().to("https://www.amazon.com");

			Thread.sleep(2000);

			driver.navigate().back(); // Facebook

			Thread.sleep(2000);

			driver.navigate().forward(); // Amazon

			Thread.sleep(2000);

			driver.navigate().refresh();

			Thread.sleep(2000);

			// We can also pass URL instance as a parameter.
			String url = "https://www.google.com";

			driver.navigate().to(url);

			Thread.sleep(2000);

		} finally {
			driver.quit();
		}
	}
}