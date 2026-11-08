package Sel_Commands;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class frame_Command {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.hyrtutorials.com/p/frames-practice.html");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

//Entering into an iFrame.

//1. Using WebElement
		//WebElement frameElement = driver.findElement(By.id("frm1"));
		//driver.switchTo().frame(frameElement);

//2. Using String name or ID.
		//driver.switchTo().frame("frm1");

//3. Using Index.
		driver.switchTo().frame(1);


		WebElement drpDwn = driver.findElement(By.xpath("//select[@id='course']"));
		Select select = new Select(drpDwn);
		select.selectByVisibleText("Java");

		List<WebElement> selectoptions = select.getAllSelectedOptions();

		for (WebElement selOpts : selectoptions) {
			System.out.println("Selected Option: " + selOpts.getText());
		}

	}

}
