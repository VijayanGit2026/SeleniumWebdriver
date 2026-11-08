package Sel_Commands;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class implicitlyWait_Command {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://omayo.blogspot.com/");
//implicitlyWait:
//1. The Implicit Wait in Selenium is used to tell the web driver to wait for a certain amount of time
		// before it throws a “No Such Element Exception”.
//2. The default value is ‘Zero’.
//3. Once we set the time, the web driver will wait for the element for that time before throwing an exception.
//4. We need to add implicit wait at only once because it’s used for globally (applicable for all the elements).

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3)); // 3 seconds.

		driver.findElement(By.className("dropbtn")).click();

		driver.findElement(By.linkText("Flipkart")).click();

		driver.navigate().back();

		driver.findElement(By.className("dropbtn")).click();

		driver.findElement(By.linkText("Facebook")).click();


	}

}
