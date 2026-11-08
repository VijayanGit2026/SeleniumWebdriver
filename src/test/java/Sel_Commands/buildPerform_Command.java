package Sel_Commands;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class buildPerform_Command {

	public static void main(String[] args) throws Exception {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://omayo.blogspot.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		WebElement username = driver.findElement(By.xpath("//input[@name='userid']"));
		username.sendKeys("Vijayan");

		Actions act = new Actions(driver);
		act.sendKeys(Keys.TAB).sendKeys("Vijay@54321");

//build() method in Actions class is use to create chain of action or operation we want to perform.
//perform() this method in Actions Class is use to execute chain of action which are build using Action build method.
//Build() method will create the Action but perform() method will complete the Action.
//Without build().perform()  the action commands will not work.

		act.sendKeys(Keys.TAB).sendKeys(Keys.ENTER).build().perform();

	}

}
