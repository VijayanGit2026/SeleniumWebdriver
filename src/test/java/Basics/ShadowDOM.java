package Basics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ShadowDOM {

	public static void main(String[] args) throws Exception {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		try {
			driver.manage().window().maximize();
			driver.get("https://selectorshub.com/xpath-practice-page/");

			System.out.println("Title : " + driver.getTitle());

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

			// Shadow host
			WebElement host = wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("#userName")));
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", host);

			// Level 1 shadow root -> UserName input
			SearchContext shadow = host.getShadowRoot();
			WebElement name = wait.until(d -> shadow.findElement(By.cssSelector("#kils")));
			name.sendKeys("ShadowDOM");
			System.out.println("Typed in UserName: " + name.getDomProperty("value"));

			// Nested shadow root -> pizza input
			SearchContext nested = shadow.findElement(By.cssSelector("#app2")).getShadowRoot();
			WebElement pizza = nested.findElement(By.cssSelector("#pizza"));
			pizza.sendKeys("Margherita");
			System.out.println("Typed in Pizza: " + pizza.getDomProperty("value"));

			Thread.sleep(3000);
		} finally {
			driver.quit();
		}
	}
}