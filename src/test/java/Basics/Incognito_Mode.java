package Basics;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Incognito_Mode {

	public static void main(String[] args) {

		WebDriverManager.chromedriver().setup();

		ChromeOptions opt = new ChromeOptions(); // Step: 01

		opt.addArguments("--incognito"); // Step: 02

		WebDriver driver = new ChromeDriver(opt); // Step: 03

		try {
			driver.manage().window().maximize();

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