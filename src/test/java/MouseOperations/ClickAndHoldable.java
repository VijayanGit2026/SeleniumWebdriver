package MouseOperations;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ClickAndHoldable {

	public static void main(String[] args) throws Exception {

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://selenium08.blogspot.com/2020/01/click-and-hold.html");

		WebElement mousePointer = driver.findElement(By.xpath("//li[text()= 'C']"));

		Actions act = new Actions(driver);

		//1. clickAndHold
		act.moveToElement(mousePointer);
		act.clickAndHold().perform();

		// 2. release
		Thread.sleep(5000);
		act.release(mousePointer).perform();

	}

}
