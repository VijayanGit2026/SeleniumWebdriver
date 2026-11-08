package MouseOperations;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class MouseHover {

	public static void main(String[] args) throws Exception {

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();

		driver.findElement(By.xpath("//button[contains(text(),'✕')]")).click();

		Thread.sleep(2000);
		WebElement Electronics = driver.findElement(By.xpath("//div[contains(text(),'Electronics')]"));
		Actions act1 = new Actions(driver);
		Thread.sleep(5000);
		act1.moveToElement(Electronics).perform();

		WebElement Peripherals = driver.findElement(By.xpath("//a[normalize-space()='Computer Peripherals']"));
		Actions act2 = new Actions(driver);
		Thread.sleep(5000);
		act2.moveToElement(Peripherals).perform();

		WebElement Monitors = driver.findElement(By.xpath("	//a[normalize-space()='Monitors']"));
		Actions act3 = new Actions(driver);
		Thread.sleep(5000);
		act3.moveToElement(Monitors).click().perform();

	}

}
