package Sel_Commands;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class getWindowHandle_Handles_SwitchTo_Window_Cmd {

	public static void main(String[] args) throws Exception {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://omayo.blogspot.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		String firstWindow = driver.getWindowHandle();

		Thread.sleep(3000);
		driver.findElement(By.linkText("Open a popup window")).click();

		Thread.sleep(3000);
		Set<String> multipleWindows = driver.getWindowHandles();

		Iterator<String> itr = multipleWindows.iterator();

		while (itr.hasNext()) {
			String window = itr.next();
			driver.switchTo().window(window);
			if (driver.getTitle().equals("Basic Web Page Title")) {
				driver.close();

			}
		}
		Thread.sleep(3000);
		driver.switchTo().window(firstWindow);

	}

}
