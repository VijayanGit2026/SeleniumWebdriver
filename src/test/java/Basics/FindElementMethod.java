package Basics;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FindElementMethod {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();

            WebDriverWait wait = new WebDriverWait(
                    driver,
                    Duration.ofSeconds(10)
            );

            driver.get("https://the-internet.herokuapp.com/login");

            Thread.sleep(2000);

            // 1. Single element - When a single element is present on a web page,
            // it returns the single element.

            WebElement singleWebelement = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.id("username")
                    )
            );

            singleWebelement.sendKeys("tomsmith");

            System.out.println(
                    "Single element found: " + singleWebelement.getAttribute("id")
            );

            Thread.sleep(2000);

            // 2. Multiple elements - When multiple elements match a locator,
            // findElement() returns the first matching element.

            WebElement multipleWebelement = driver.findElement(
                    By.cssSelector("input")
            );

            System.out.println(
                    "First matching input element: "
                            + multipleWebelement.getAttribute("id")
            );

            Thread.sleep(2000);

            // 3. No element - When no element is present on a web page,
            // findElement() throws a NoSuchElementException.

            try {
                WebElement thirdWebelement = driver.findElement(
                        By.id("emailX")
                );

                thirdWebelement.sendKeys("Facebook");

            } catch (NoSuchElementException e) {
                System.out.println(
                        "No element found. NoSuchElementException occurred as expected."
                );
            }

            System.out.println("Chrome is launched and the examples are completed.");

            Thread.sleep(2000);

        } finally {
            driver.quit();
        }
    }
}
