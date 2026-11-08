package Sel_Commands;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class parentFrame_Command {

	public static void main(String[] args) {

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.automationtesting.in/Frames.html");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.xpath("//a[normalize-space()='Iframe with in an Iframe']")).click();

		// Switch to parent iFrame.
		WebElement iFrame1 = driver.findElement(By.xpath("//iframe[@src='MultipleFrames.html']"));
		driver.switchTo().frame(iFrame1);

		// Switch to child iFrame.
		WebElement iFrame2 = driver.findElement(By.cssSelector("iframe[src='SingleFrame.html']"));
		driver.switchTo().frame(iFrame2);

		// Send the values to the textbox.
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Success..");

		// Switch back from child frame to its parent frame.
		driver.switchTo().parentFrame();
//parentFrame():
//This method switches the control to the parent frame of the current iframe.
		WebElement displayText = driver.findElement(By.xpath("//h5[normalize-space()='Nested iFrames']"));
		System.out.println("Parent frame inner text: " + displayText.getText());
	}

}
