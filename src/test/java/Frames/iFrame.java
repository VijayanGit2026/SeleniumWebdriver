package Frames;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class iFrame {

	public static void main(String[] args) throws Exception {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://www.selenium.dev/selenium/docs/api/java/index.html?overview-summary.html");
		driver.manage().window().maximize();

		// driver.findElement(By.linkText("org.openqa.selenium")).click(); //We can't directly enter into an iFrame.
//First iFrame:
		driver.switchTo().frame("packageListFrame"); // goes to iFrame.
		WebElement innerText1 = driver.findElement(By.xpath("//a[normalize-space()='org.openqa.selenium']"));
		innerText1.click();
		System.out.println("First iFrame: " + innerText1.getText());
		driver.switchTo().defaultContent(); // comes out of iFrame.
		Thread.sleep(3000);

//Second iFrame:
		driver.switchTo().frame("packageFrame");
		WebElement innerText2 = driver.findElement(By.xpath("//span[normalize-space()='Alert']"));
		innerText2.click();
		System.out.println("Second iFrame: " + innerText2.getText());
		driver.switchTo().defaultContent();
		Thread.sleep(2000);

//Third iFrame:
		driver.switchTo().frame("classFrame");
		WebElement innerText3 =	driver.findElement(By.xpath("/html[1]/body[1]/header[1]/nav[1]/div[1]/div[1]/ul[1]/li[8]/a[1]"));
		innerText3.click();
		System.out.println("Third iFrame: " + innerText3.getText());
		driver.switchTo().defaultContent();



	}

}
