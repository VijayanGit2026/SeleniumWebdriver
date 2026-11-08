package URL_Links;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LinkNewTab {
//How to open a link in new tab ?
	public static void main(String[] args) {

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/login/");

//First Way..
		driver.switchTo().newWindow(WindowType.TAB)
				.get("https://www.facebook.com/recover/initiate/?ars=facebook_login");

//Second Way..
		String tab = Keys.chord(Keys.CONTROL, Keys.RETURN);
		driver.findElement(By.linkText("Forgotten account?")).sendKeys(tab);

	}

}
