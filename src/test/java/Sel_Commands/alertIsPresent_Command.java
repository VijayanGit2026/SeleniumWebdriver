package Sel_Commands;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class alertIsPresent_Command {

	public static void main(String[] args) throws Exception {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");

		Thread.sleep(3000);
		driver.findElement(By.cssSelector("button[onclick='jsAlert()']")).click();

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3)); // 3 seconds
		wait.until(ExpectedConditions.alertIsPresent());

		Alert alert = driver.switchTo().alert();

		String textOnAlert = alert.getText(); // getText() -alert
		System.out.println("Text on Alert: " + textOnAlert);

		Thread.sleep(3000);
		alert.accept(); // accept the alert

	}

}
