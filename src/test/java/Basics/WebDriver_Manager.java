
package Basics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WebDriver_Manager {

    public static void main(String[] args) throws Exception {

        // Chrome WebDriverManager
        WebDriverManager.chromedriver().setup();

        WebDriver driver1 = new ChromeDriver();

        try {
            driver1.get("https://www.google.com");
            System.out.println("Chrome Browser is launched");

            Thread.sleep(2000);
        }
        finally {
            driver1.quit();
        }

        // Firefox WebDriverManager
        WebDriverManager.firefoxdriver().setup();

        WebDriver driver2 = new FirefoxDriver();

        try {
            driver2.get("https://www.google.com");
            System.out.println("Firefox Browser is launched");

            Thread.sleep(2000);
        }
        finally {
            driver2.quit();
        }

        // Edge WebDriverManager
        WebDriverManager.edgedriver().setup();

        WebDriver driver3 = new EdgeDriver();

        try {
            driver3.get("https://www.google.com");
            System.out.println("Edge Browser is launched");

            Thread.sleep(2000);
        }
        finally {
            driver3.quit();
        }
    }
}
