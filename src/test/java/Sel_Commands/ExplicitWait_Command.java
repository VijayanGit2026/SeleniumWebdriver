package Sel_Commands;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ExplicitWait_Command {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://omayo.blogspot.com/");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // Step 01

		driver.findElement(By.className("dropbtn")).click();

		// Explicit wait -Only will wait for the below web element.
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Flipkart"))); // Step 02

		// visibilityOfElementLocated
		driver.findElement(By.linkText("Flipkart")).click();

		driver.navigate().back();

		driver.findElement(By.className("dropbtn")).click();

		driver.findElement(By.linkText("Facebook")).click();

	}

}
