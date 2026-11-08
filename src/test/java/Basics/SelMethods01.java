package Basics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SelMethods01 {

	// get(url), getTitle(), getCurrentUrl(), getPageSource() methods in Selenium.

	public static void main(String[] args) {

		// Updated ChromeDriver location
		System.setProperty("webdriver.chrome.driver",
				"D:\\Automation\\WebDrivers\\ChromeDriver\\chromedriver-win64\\chromedriver.exe");

		WebDriver driver = new ChromeDriver();

		try {
			// Methods in Selenium

			driver.get("https://www.google.com");

			Thread.sleep(2000);

			System.out.println("Class: " + driver.getClass());

			System.out.println("Title of the WebPage is: " + driver.getTitle());

			System.out.println("Current URL of the WebPage is: " + driver.getCurrentUrl());

			// System.out.println("Page source of the WebPage is: "
			// + driver.getPageSource());

			System.out.println("Chrome driver is successfully launched");

		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			e.printStackTrace();

		} finally {
			driver.quit();
		}
	}
}