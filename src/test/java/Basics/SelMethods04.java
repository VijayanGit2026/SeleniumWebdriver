package Basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

// getText(), getAttribute(), sendKeys() & clear()

public class SelMethods04 {

    public static void main(String[] args) {

        // Updated ChromeDriver location
        System.setProperty("webdriver.chrome.driver",
                "D:\\Automation\\WebDrivers\\ChromeDriver\\chromedriver-win64\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();

            // Open practice login page
            driver.get("https://the-internet.herokuapp.com/login");

            Thread.sleep(2000);

            // 1. sendKeys()
            WebElement username = driver.findElement(By.id("username"));

            username.sendKeys("Vijayan");

            Thread.sleep(2000);

            // 2. clear()
            username.clear();

            Thread.sleep(2000);

            // 3. getAttribute()
            WebElement attributeValue1 =
                    driver.findElement(By.id("username"));

            System.out.println("Username placeholder: "
                    + attributeValue1.getAttribute("placeholder"));

            WebElement attributeValue2 =
                    driver.findElement(By.id("password"));

            System.out.println("Password placeholder: "
                    + attributeValue2.getAttribute("placeholder"));

            // 4. getText()
            WebElement innerText =
                    driver.findElement(By.cssSelector("button[type='submit']"));

            System.out.println("Result of getText(): "
                    + innerText.getText());

            Thread.sleep(2000);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            e.printStackTrace();

        } finally {
            driver.quit();
        }
    }
}