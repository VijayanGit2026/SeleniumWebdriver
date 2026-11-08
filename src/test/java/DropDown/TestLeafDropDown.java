package DropDown;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import io.github.bonigarcia.wdm.WebDriverManager;

public class TestLeafDropDown {

	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();

		ChromeOptions options = new ChromeOptions();
		options.addArguments("--remote-allow-origins=*");

		WebDriver driver = new ChromeDriver(options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.manage().window().maximize();

		String url = "https://www.leafground.com/select.xhtml";
		driver.get(url);

		WebElement selectDropdown = driver
				.findElement(By.xpath("//span[@class='ui-button-icon-primary ui-icon ui-icon-triangle-1-s']"));

		selectDropdown.click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//li[text()='PostMan' ]")).click();
		selectDropdown.click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//li[text()='AWS' ]")).click();
		
		
	}
}
