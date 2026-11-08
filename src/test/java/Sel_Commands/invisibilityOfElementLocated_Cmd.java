package Sel_Commands;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class invisibilityOfElementLocated_Cmd {

	public static void main(String[] args) throws Exception {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://omayo.blogspot.com/");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(25)); // Step 01

		driver.findElement(By.xpath("//div[@id='deletesuccess']"));

		// Explicit wait -Only will wait for the below web element.
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//div[@id='deletesuccess']"))); // Step 02

		// invisibilityOfElementLocated
		driver.findElement(By.id("alert2")).click();
		Thread.sleep(3000);
		driver.switchTo().alert().accept();

	}

}
