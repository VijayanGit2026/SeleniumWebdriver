package Sel_Commands;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class getClass_Command {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//1. getClass( ) method is one of the Object Class methods.
//   As all the other Classes in Java are the sub classes of the Object Class,
//   any Class can access this method using its object.
//2. getClass( ) method returns the run time class name of the object.
//3. For Example:
//	o	ClassOne object1 = new ClassOne( );
//	o	object1.getClass( );  //Returns the run time class name of the object 'object1'
//4. When we print the above statement, it will give the output as class ClassOne.
//5. getClass.getSimpleName; is the easiest way to get Class name as String.

		String driverObjRefClass = driver.getClass().getSimpleName();
		System.out.println("The class name is : " + driverObjRefClass);

	}

}
