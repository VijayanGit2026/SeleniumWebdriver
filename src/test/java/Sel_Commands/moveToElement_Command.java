package Sel_Commands;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class moveToElement_Command {

	public static void main(String[] args) throws Exception {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://omayo.blogspot.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		WebElement target1 = driver.findElement(By.xpath("//span[@id='blogsmenu']"));

		WebElement target2 = driver.findElement(By.xpath("//span[normalize-space()='SeleniumOneByArun']"));

		Actions act = new Actions(driver);

		Thread.sleep(3000);
		act.moveToElement(target1).perform();

		Thread.sleep(3000);
		act.moveToElement(target2).click().perform();

	}

}
