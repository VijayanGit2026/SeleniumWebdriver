package MouseOperations;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ImageDragAndDrop {

	public static void main(String[] args)  {

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.globalsqa.com/demo-site/draganddrop/");

		driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class='demo-frame lazyloaded']")));


		WebElement pic1 = driver.findElement(By.xpath("//li[1]"));
		WebElement pic2 = driver.findElement(By.xpath("//li[2]"));

		WebElement trash = driver.findElement(By.id("trash"));


		Actions act1 = new Actions(driver);
		act1.dragAndDrop(pic1, trash).perform();
		act1.dragAndDrop(pic2, trash).perform();

	}

}
