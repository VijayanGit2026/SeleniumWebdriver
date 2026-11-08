package Frames;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ParentFrame {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.w3schools.com/html/tryit.asp?filename=tryhtml_iframe_height_width");

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.switchTo().frame("iframeResult"); //switch to outer iFrame.

		driver.switchTo().frame(0); //switch to inner iFrame.

		System.out.println("Text present inside the inner frame: " +driver.findElement(By.xpath("//h1")).getText());

		driver.switchTo().parentFrame(); //go to parent frame /outer frame.
		WebElement text = driver.findElement(By.xpath("//p[contains(text(),'You can use the height and width attributes to spe')]"));
		System.out.println("Text present in outer frame: " +text.getText());

	}

}
