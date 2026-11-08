package JavaScriptExecuter;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class FlashMethod {

	public static void main(String[] args) throws Exception {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.facebook.com/");

		// Flash
		WebElement logo = driver.findElement(By.xpath("//img[@alt='Facebook']"));
		FlashMethod.flash(logo, driver);
		driver.close();
	}

	public static void flash(WebElement element, WebDriver driver) {

		@SuppressWarnings("unused")
		JavascriptExecutor js = (JavascriptExecutor) driver;

		String bgColor = element.getCssValue("backgroundColor");

		for (int i = 0; i < 15; i++) {
			changeColor("#000000", element, driver); // 1
			changeColor(bgColor, element, driver); // 2
		}

	}

	public static void changeColor(String color, WebElement element, WebDriver driver) {
		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript("arguments[0].style.backgroundColor = '" + color + "'", element);

		try {
			Thread.sleep(100);
		} catch (Exception e) {

		}
	}

}
