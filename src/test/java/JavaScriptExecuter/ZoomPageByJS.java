package JavaScriptExecuter;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ZoomPageByJS {

	public static void main(String[] args) throws Exception {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.facebook.com/");

		// To Zoom Page In and Out.
		ZoomPageByJS.zoomPageByJS(driver);

	}

	public static void zoomPageByJS(WebDriver driver) throws Exception {
		// "document.body.style.zoom='50%'" is an Java Script.
		JavascriptExecutor js = (JavascriptExecutor) driver;
		Thread.sleep(2000);
		js.executeScript("document.body.style.zoom='10%'"); // Default Zoom is 100%.
		Thread.sleep(2000);
		js.executeScript("document.body.style.zoom='50%'");
		Thread.sleep(2000);
		js.executeScript("document.body.style.zoom='150%'");
		Thread.sleep(2000);
		driver.close();
	}

}
