package Basics;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Headless_Automation {

	public static void main(String[] args) {

		WebDriverManager.chromedriver().setup();

		ChromeOptions opt = new ChromeOptions();

		opt.addArguments("--headless");

		WebDriver driver = new ChromeDriver(opt);

		try {
			driver.get("https://www.facebook.com");

			Thread.sleep(2000);

			System.out.println("Title of the page: " + driver.getTitle());
			System.out.println("URL of the page: " + driver.getCurrentUrl());

		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			e.printStackTrace();

		} finally {
			driver.quit();
		}
	}
}