package KeyboardOperations;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SingleKeyAction {

	public static void main(String[] args) throws Exception {

		System.setProperty("webdriver.chrome.driver",
				"C:\\Testing Softwares\\Browser Drivers\\Chrome\\chromedriver_win32\\chromedriver.exe");

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://the-internet.herokuapp.com/key_presses");

		Actions act = new Actions(driver);

		Thread.sleep(2000);
		act.sendKeys(Keys.ENTER).perform();

		Thread.sleep(2000);
		act.sendKeys(Keys.BACK_SPACE).perform();

		Thread.sleep(2000);
		act.sendKeys(Keys.ESCAPE).perform();

		Thread.sleep(2000);
		act.sendKeys(Keys.SPACE).perform();

	}

}
