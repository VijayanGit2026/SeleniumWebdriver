package XpathAxes;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Ancestor {
	public static void main(String[] args) {

		System.setProperty("webdriver.chrome.driver",
				"C:\\Testing Softwares\\Browser Drivers\\Chrome\\chromedriver_win32\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/r.php");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

		driver.findElement(By.xpath("//label[contains(text(),'Female')]/ancestor::div[2]//input[@name='lastname']"))
				.sendKeys("Ancestor");

		System.out.println("Ancestor Axes is Clicked");

	}
}
