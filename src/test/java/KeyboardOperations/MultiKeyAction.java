package KeyboardOperations;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class MultiKeyAction {

	@SuppressWarnings("unused")
	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://text-compare.com/");

		Actions act = new Actions(driver);

		WebElement input1 = driver.findElement(By.id("inputText1"));
		WebElement input2 = driver.findElement(By.id("inputText2"));

		input1.clear();
		input1.sendKeys("Selenium is an Automation Tool");
//keyDown & keyUp: It should only be used with modifier keys like Control, Alt, and Shift
		// CTRL + A
		act.keyDown(Keys.CONTROL);
		act.keyDown("a"); // Performs keypress without release.
		act.keyUp(Keys.CONTROL); // Performs key release.
		act.perform();

		// CTRL + C
		act.keyDown(Keys.CONTROL);
		act.keyDown("c");
		act.keyUp(Keys.CONTROL);
		act.perform();

		// Tab key
		act.sendKeys(Keys.TAB);

		// CTRL + V
		act.keyDown(Keys.CONTROL);
		act.keyDown("v");
		act.keyUp(Keys.CONTROL);
		act.perform();

		driver.findElement(By.className("compareButtonText")).click();

	}

}
