package Sel_Commands;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class alertSendKeys_Command {

	public static void main(String[] args) throws Exception {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");

		Thread.sleep(3000);
		driver.findElement(By.cssSelector("button[onclick='jsPrompt()']")).click();

		Alert alert = driver.switchTo().alert();

		String textOnAlert = alert.getText(); // getText() -alert
		System.out.println("Text on Alert: " + textOnAlert);

		Thread.sleep(3000);
		alert.sendKeys("Hi.. Vijayan..."); //SendKeys on alert

		Thread.sleep(3000);
		alert.accept(); // accept the alert

	}

}
