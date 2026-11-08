package Basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

// isDisplayed, isEnabled, isSelected Methods in Selenium.

public class SelMethods02 {

    public static void main(String[] args) throws InterruptedException {

        // Updated ChromeDriver location
        System.setProperty("webdriver.chrome.driver",
                "D:\\Automation\\WebDrivers\\ChromeDriver\\chromedriver-win64\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://rahulshettyacademy.com/AutomationPractice/");

            Thread.sleep(2000);

            WebElement checkBoxOption1 =
                    driver.findElement(By.id("checkBoxOption1"));

            WebElement checkBoxOption2 =
                    driver.findElement(By.id("checkBoxOption2"));

            WebElement checkBoxOption3 =
                    driver.findElement(By.id("checkBoxOption3"));

            // CheckBox 1
            System.out.println("Before CheckBox 1 is Clicked: ");
            System.out.println(checkBoxOption1.isDisplayed());
            System.out.println(checkBoxOption1.isSelected());
            System.out.println(checkBoxOption1.isEnabled());

            checkBoxOption1.click();

            Thread.sleep(2000);

            System.out.println("After CheckBox 1 is Clicked: ");
            System.out.println(checkBoxOption1.isDisplayed());
            System.out.println(checkBoxOption1.isSelected());
            System.out.println(checkBoxOption1.isEnabled());

            // CheckBox 2
            System.out.println("Before CheckBox 2 is Clicked: ");
            System.out.println(checkBoxOption2.isDisplayed());
            System.out.println(checkBoxOption2.isSelected());
            System.out.println(checkBoxOption2.isEnabled());

            checkBoxOption2.click();

            Thread.sleep(2000);

            System.out.println("After CheckBox 2 is Clicked: ");
            System.out.println(checkBoxOption2.isDisplayed());
            System.out.println(checkBoxOption2.isSelected());
            System.out.println(checkBoxOption2.isEnabled());

            // CheckBox 3
            System.out.println("Before CheckBox 3 is Clicked: ");
            System.out.println(checkBoxOption3.isDisplayed());
            System.out.println(checkBoxOption3.isSelected());
            System.out.println(checkBoxOption3.isEnabled());

            checkBoxOption3.click();

            Thread.sleep(2000);

            System.out.println("After CheckBox 3 is Clicked: ");
            System.out.println(checkBoxOption3.isDisplayed());
            System.out.println(checkBoxOption3.isSelected());
            System.out.println(checkBoxOption3.isEnabled());

        } finally {
            driver.quit();
        }
    }
}