package Sel_Commands;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class keyDownKeyUp_Command {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("http://omayo.blogspot.com/");
		driver.manage().window().maximize();

		WebElement mouseAction = driver.findElement(By.linkText("compendiumdev"));

		Actions act = new Actions(driver);
//keyDown()
//1. Performs keypress without release.
//2. It should only be used with modifier keys like Control, Alt, and Shift.

//keyUp()
//1. Performs key release.
//2. It should only be used with modifier keys like Control, Alt, and Shift.

//Perform()
//1. Perform the chain of actions stored in the Action Chains object.

		act.moveToElement(mouseAction).perform();

		act.keyDown(Keys.CONTROL).click().keyDown(Keys.CONTROL).perform();

	}

}
