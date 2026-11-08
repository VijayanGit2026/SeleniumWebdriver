package XpathAxes;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FollowingSibling {
	public static void main(String[] args) {

		System.setProperty("webdriver.chrome.driver",
				"C:\\Testing Softwares\\Browser Drivers\\Chrome\\chromedriver_win32\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

		driver.findElement(By.xpath("//a[contains(text(),'Best Sellers')]/following-sibling::a[8]")).click();
		
		System.out.println("Current Title: "+driver.getTitle());

		System.out.println("Following-Sibling Axes is Clicked");

	}
}
