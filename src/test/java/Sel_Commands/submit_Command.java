package Sel_Commands;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class submit_Command {
	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.findElement(By.xpath("//input[@id='email']")).sendKeys("UserName");

		driver.findElement(By.xpath("//input[@id='pass']")).sendKeys("Password");

// submit() -method is applicable only for <form> tag and makes handling of form easier.
// It can be used with any element inside a form.
// The click() is only applicable to buttons with type submit in a form.
// If a form has a submit of type button, the submit() method cannot be used.
// Also, if a button is outside <form>, then submit() will not work.

		driver.findElement(By.xpath("//input[@id='pass']")).submit();

	}
}
