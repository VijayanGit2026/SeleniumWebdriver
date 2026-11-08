package URL_Links;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ToolTipCapture {
//How to capture tool tip of the web element ?
	public static void main(String[] args) {

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://jqueryui.com/tooltip/");
		driver.manage().window().maximize();
		driver.switchTo().frame(0);

		WebElement inputBox = driver.findElement(By.tagName("input"));

		String toolTipText = inputBox.getAttribute("title");

		System.out.println("ToolTip Text is : " +toolTipText);






	}

}
