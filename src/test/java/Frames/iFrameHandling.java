package Frames;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class iFrameHandling {

	public static void main(String[] args) throws Exception {

		System.setProperty("webdriver.chrome.driver",
				"C:\\Testing Softwares\\Browser Drivers\\Chrome\\chromedriver_win32\\chromedriver.exe");

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://mail.rediff.com/");
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

		// driver.switchTo().frame(0); // 1.Index Basis

		// driver.switchTo().frame("moneyiframe"); // 2.ID or Name

		WebElement frame = driver.findElement(By.cssSelector("iframe.moneyiframe")); // 3.WebElement
		driver.switchTo().frame(frame);
		String text = driver.findElement(By.id("nseindex")).getText();
		System.out.println(text);
		driver.switchTo().defaultContent();
		driver.findElement(By.partialLinkText("Sign")).click();
		//driver.close();
	}
}
