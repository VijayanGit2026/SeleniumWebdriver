package Frames;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class InnerFrame {

	public static void main(String[] args) throws Exception {

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.automationtesting.in/Frames.html");
		driver.findElement(By.xpath("//a[normalize-space()='Iframe with in an Iframe']")).click();
		WebElement outerIframe = driver.findElement(By.xpath("//*[@id=\'Multiple\']/iframe"));
		driver.switchTo().frame(outerIframe);
		// System.out.println("First iFrame: " + outerIframe.getText());

		WebElement innerIframe = driver.findElement(By.xpath("/html/body/section/div/div/iframe"));
		driver.switchTo().frame(innerIframe);
		// System.out.println("Second iFrame: " + innerIframe.getText());

		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Hi.. Vijayan..");

	}

}
