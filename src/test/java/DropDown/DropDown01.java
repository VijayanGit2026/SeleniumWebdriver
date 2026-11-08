package DropDown;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DropDown01 {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.findElement(By.partialLinkText("Create new accou")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		WebElement birthDetails = driver.findElement(By.partialLinkText("Create new accou"));
		birthDetails.click();
		WebElement ddrop = driver.findElement(By.id("day"));
		WebElement mdrop = driver.findElement(By.id("month"));
		WebElement ydrop = driver.findElement(By.id("year"));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

		Select dd = new Select(ddrop);
		Select md = new Select(mdrop);
		Select yd = new Select(ydrop);

		dd.selectByIndex(1); //By HTML index value.
		md.selectByValue("5"); //By HTML attribute value.
		yd.selectByVisibleText("1995"); //By HTML Text value.

		List<WebElement> values = md.getOptions(); //getOption is used
		System.out.println("Available months: " +values.size());
			for(WebElement str : values)
			{
				System.out.println(str.getText());
			}
				System.out.println("Chrome is launched");
		//driver.close();

	}

}
