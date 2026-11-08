package Basics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WithoutUsingSendKeys {

	public static void main(String[] args) {

		WebDriverManager.chromedriver().setup();

		WebDriver driver = new ChromeDriver();

		try {
			driver.manage().window().maximize();

			driver.navigate().to("https://www.facebook.com");

			// Diagnostics: shows what page actually loaded
			System.out.println("URL   : " + driver.getCurrentUrl());
			System.out.println("Title : " + driver.getTitle());

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

			WebElement username = wait.until(ExpectedConditions.presenceOfElementLocated(
					By.cssSelector("input#email, input[name='email'], input[type='email']")));

			WebElement pass = wait.until(ExpectedConditions.presenceOfElementLocated(
					By.cssSelector("input#pass, input[name='pass'], input[type='password']")));

			JavascriptExecutor jse = (JavascriptExecutor) driver;

			jse.executeScript("arguments[0].value='Selenium'", username);

			jse.executeScript("arguments[0].setAttribute('value','WebDriver')", pass);

			System.out.println("Values set without sendKeys");

			Thread.sleep(3000); // so you can see the result before the browser closes
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			driver.quit();
		}
	}
}