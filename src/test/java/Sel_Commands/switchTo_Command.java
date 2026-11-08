package Sel_Commands;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class switchTo_Command {

	@SuppressWarnings("unused")
	public static void main(String[] args) throws Exception {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://the-internet.herokuapp.com/javascript_alerts");

// 1. switchTo().alert()
		driver.findElement(By.xpath("//button[@onclick='jsAlert()']")).click();
		Thread.sleep(3000);
		driver.switchTo().alert().accept(); // To click 'OK' button by using accept() method.

//2. switchTo().frame()
		driver.switchTo().newWindow(WindowType.WINDOW).get("https://demo.automationtesting.in/Frames.html");
		driver.findElement(By.xpath("//a[normalize-space()='Iframe with in an Iframe']")).click();
		WebElement outerIframe = driver.findElement(By.xpath("//*[@id=\'Multiple\']/iframe"));

		driver.switchTo().frame(outerIframe);

		WebElement innerIframe = driver.findElement(By.xpath("/html/body/section/div/div/iframe"));
		driver.switchTo().frame(innerIframe);

		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Hi.. Vijayan..");

		// Steps to find window id's.
		Set<String> multipleWindows = driver.getWindowHandles();

		Iterator<String> itr = multipleWindows.iterator();

		String firstWindow = itr.next();
		String secondWindow = itr.next();

//3. switchTo().window()
		driver.switchTo().window(firstWindow); // switching to first window.
		driver.findElement(By.xpath("//*[@id=\"content\"]/div/ul/li[3]/button")).click();
		Thread.sleep(3000);
		Alert alert = driver.switchTo().alert();
		alert.sendKeys("Hi..alert..");
		alert.accept();

	}

}
