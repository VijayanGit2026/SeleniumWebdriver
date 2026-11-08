package URL_Links;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class MultiNewTab {
//Hot to open a URL’s in a Multiple Tabs & Windows ?
	public static void main(String[] args) {

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com"); // First URL First Window First Tab.

		driver.switchTo().newWindow(WindowType.TAB);

		driver.get("https://www.amazon.com"); // Second URL in First Window Second Tab.

		driver.switchTo().newWindow(WindowType.WINDOW);

		driver.get("https://www.wikipedia.com"); // Third URL in Second Window First Tab.

		driver.quit();

	}

}
