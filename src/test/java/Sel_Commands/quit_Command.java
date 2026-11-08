package Sel_Commands;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class quit_Command {
	public static void main(String[] args) throws Exception {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.switchTo().newWindow(WindowType.WINDOW).get("https://www.wikipedia.com/");
		driver.switchTo().newWindow(WindowType.WINDOW).get("https://www.instagram.com/");
		Thread.sleep(3000);

//quit()
		// 1.The driver.quit() is used to quit the whole browser session
		// along with all the associated browser windows, tabs and pop-ups.
		driver.quit();
	}
}
