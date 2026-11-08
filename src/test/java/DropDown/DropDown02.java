package DropDown;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DropDown02 {

	public static void main(String[] args) {

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.findElement(By.partialLinkText("Create new accou")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

		WebElement birthDetails = driver.findElement(By.partialLinkText("Create new accou"));
		birthDetails.click();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

		Select dd = new Select(driver.findElement(By.id("day")));
		Select md = new Select(driver.findElement(By.id("month")));
		Select yd = new Select(driver.findElement(By.id("year")));

		dd.selectByIndex(7); //By HTML index value.
		md.selectByValue("12"); //By HTML tag value.
		yd.selectByVisibleText("2020"); //By HTML Text value.

	}

}
