package Sel_Commands;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class keysSendKeys_Command {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("http://omayo.blogspot.com/");

//sendKeys()
//1.SendKeys with WebElement is used to provide the input value on the text field.
//2.SendKeys with Actions class is used to do Keyboard operations.

		driver.findElement(By.xpath("//input[@name='userid']")).sendKeys("Vijayan");

		Actions act = new Actions(driver);

		act.sendKeys(Keys.TAB).perform();

		driver.findElement(By.xpath("//input[@name='pswrd']")).sendKeys("Vijay@54321");

		act.sendKeys(Keys.TAB).perform();

		act.sendKeys(Keys.ENTER).perform();

	}

}
