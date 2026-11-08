package Sel_Commands;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class getPageSource_Command {
	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

// getPageSource() –
//1. it returns the source code of the current web page loaded in the browser,
//2. it doesnot takes any parameters and returns a String value as a result.
		System.out.println(driver.getPageSource());
	}
}
