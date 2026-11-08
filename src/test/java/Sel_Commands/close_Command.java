package Sel_Commands;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class close_Command {
	public static void main(String[] args) throws Exception {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Thread.sleep(3000);

		driver.switchTo().newWindow(WindowType.WINDOW).get("https://www.wikipedia.com/");
		Thread.sleep(3000);

// close()
		//1.driver.close() command is used to close the current browser window having focus.
		//2.In case there is only one browser open then calling driver.close() quits the whole browser session.
		driver.close();
	}
}
