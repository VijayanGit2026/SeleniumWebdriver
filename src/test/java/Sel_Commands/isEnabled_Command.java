package Sel_Commands;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class isEnabled_Command {
	public static void main(String[] args) throws Exception {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://omayo.blogspot.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

// isEnabled() method is used to check if the web element is enabled or disabled within the web page.
// It returns “true” if the specified web element is enabled on the web page
// otherwise returns “false” if the web element is disabled on the web page.

		WebElement button1 = driver.findElement(By.xpath("//button[@id='but2']"));
		WebElement button2 = driver.findElement(By.xpath("//button[@id='but1']"));

		System.out.println("Is Button 01 is Enabled ? " + button1.isEnabled());
		System.out.println("Is Button 02 is Enabled ? " + button2.isEnabled());

	}
}
