package Sel_Commands;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class elementToBeClickable_Cmd {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://omayo.blogspot.com/");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(12)); // Step 01

		driver.findElement(By.xpath("//button[normalize-space()='Check this']")).click();

		// Explicit wait -Only will wait for the below web element.
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='dte']"))); // Step 02

		//elementToBeClickable
		driver.findElement(By.xpath("//input[@id='dte']")).click();

	}

}
