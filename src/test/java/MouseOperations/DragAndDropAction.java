package MouseOperations;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DragAndDropAction {

	public static void main(String[] args) throws Exception {

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demo.guru99.com/test/drag_drop.html");

		// Bank
		Thread.sleep(2000);
		WebElement bankDrag = driver.findElement(By.linkText("BANK"));
		WebElement bankDrop = driver.findElement(By.xpath("//ol[@id='bank']//li[@class='placeholder']"));

		Actions act1 = new Actions(driver);
		act1.dragAndDrop(bankDrag, bankDrop).perform();
		// 5000
		Thread.sleep(2000);
		WebElement ftDrag = driver.findElement(By.xpath("//section[@id='g-container-main']//li[2]//a[1]"));
		WebElement ftDrop = driver.findElement(By.xpath("//ol[@id='amt7']//li[@class='placeholder']"));

		Actions act2 = new Actions(driver);
		act2.dragAndDrop(ftDrag, ftDrop).perform();

		// Sales
		Thread.sleep(2000);
		WebElement salesDrag = driver.findElement(By.partialLinkText("SALES"));
		WebElement salesDrop = driver.findElement(By.xpath("//ol[@id='loan']//li[@class='placeholder']"));

		Actions act3 = new Actions(driver);
		act3.dragAndDrop(salesDrag, salesDrop).perform();

		// 5000
		Thread.sleep(2000);
		WebElement sftDrag = driver
				.findElement(By.xpath("(//a[@class='button button-orange'][normalize-space()='5000'])[2]"));
		WebElement sftDrop = driver.findElement(By.cssSelector("ol[id='amt8'] li[class='placeholder']"));

		Actions act4 = new Actions(driver);
		act4.dragAndDrop(sftDrag, sftDrop).perform();

		WebElement Success = driver.findElement(By.linkText("Perfect!"));
		System.out.println(Success.getText());
	}

}
