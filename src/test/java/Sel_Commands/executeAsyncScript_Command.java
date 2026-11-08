package Sel_Commands;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class executeAsyncScript_Command {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://omayo.blogspot.com/");

		// executeAsyncScript -Based on timelimit it will execute.

		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("window.setTimeout(function(){alert('One');},5000);alert('Two'),3000");

	}

}
