package Sel_Commands;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class pageLoadTimeout_Command {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(3)); // 3 seconds.
//pageLoadTimeout():
//It sets the amount of time to wait for a page to load completely.
//If the page will not load within the given time, then it will throw an TimeoutException.
//By default, it is set to 0 (which equates to an infinite time out).

		driver.get("https://www.facebook.com/");

		WebElement text = driver.findElement(By.cssSelector("._8eso"));
		System.out.println(text.getText());
		driver.close();

	}

}
