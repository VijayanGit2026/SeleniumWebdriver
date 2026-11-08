package DownloadFiles;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DownloadTheFile {
//How to Download the files using Selenium WebDriver?
	public static void main(String[] args) {

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

		driver.get("https://www.flyrnai.org/compleat/ExampleFiles.jsp");

		WebElement doubleClick = driver
				.findElement(By.xpath("//a[normalize-space()='FlyRNAi_data_baseline_vs_EGF.txt']"));
		Actions act = new Actions(driver);
		act.doubleClick(doubleClick).perform();

	}

}
