package Sel_Commands;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class getText_command {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

//getText()
//1. getText() is a method which is used to get the visible inner Text (i.e. not hidden by CSS) of the Web element,
		//including sub-elements, without any leading or trailing white space.
//2. Inner text is a text between the opening tags and closing tags.
//		o	<button value="1" class="_42ft _4jy0 _6lth _4jy6 _4jy1 selected _51sy" name="login"
//		    data-testid="royal_login_button" type="submit" id="u_0_5_vb" xpath="1" style="">Log in</button>
//		o	getText(); // Log in


		WebElement innerText = driver.findElement(By.name("login"));
		System.out.println("Result of getText(): " + innerText.getText());


		System.out.println("Chrome Browser is launched");

	}

}
