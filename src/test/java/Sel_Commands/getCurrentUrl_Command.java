package Sel_Commands;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class getCurrentUrl_Command {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		// getCurrentUrl() method is used to get a current URL of the Web Page.

		String currentURL = driver.getCurrentUrl();
		System.out.println("Current URL of the Web Page: " +currentURL);

	}

}
