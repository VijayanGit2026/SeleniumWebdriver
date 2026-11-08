package Basics;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class FindElementsMethod {

    public static void main(String[] args) {

        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();

        try {
            // 1. When a single element is present on a web page,
            // it returns a list containing that single element.
            driver.get("https://the-internet.herokuapp.com/");

            Thread.sleep(2000);

            List<WebElement> singleWebElement =
                    driver.findElements(By.xpath("//h1"));

            // 4. Return type is List<WebElement>.
            System.out.println("Single element count: " + singleWebElement.size());

            // 2. When multiple elements are present on a web page,
            // it returns all matching elements.
            driver.get("https://the-internet.herokuapp.com/");

            Thread.sleep(2000);

            List<WebElement> multipleWebElement =
                    driver.findElements(By.xpath("//ul/li/a"));

            System.out.println("Multiple elements count: " + multipleWebElement.size());

            // 5. Iterate the list of elements and access each item
            // using a for/for-each loop.
            for (WebElement listOfElements : multipleWebElement) {
                System.out.println(listOfElements.getText());
            }

            // 3. When no element is present on a web page,
            // it doesn't throw any exception.
            // It returns zero elements/an empty list.
            driver.get("https://the-internet.herokuapp.com/login");

            Thread.sleep(2000);

            List<WebElement> thirdWebelement =
                    driver.findElements(By.id("emailX"));

            System.out.println("No elements: " + thirdWebelement);
            System.out.println("Size of thirdWebelement is: "
                    + thirdWebelement.size());

            System.out.println("Chrome is launched");

            Thread.sleep(2000);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            e.printStackTrace();

        } finally {
            driver.quit();
        }
    }
}