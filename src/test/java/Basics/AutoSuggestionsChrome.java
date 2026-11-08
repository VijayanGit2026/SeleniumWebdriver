package Basics;
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AutoSuggestionsChrome {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();

		try {
			driver.manage().window().maximize();

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

			driver.get("https://www.google.com/");

			Thread.sleep(2000);

			// Enter search text
			WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("q")));

			searchBox.sendKeys("Selenium");

			Thread.sleep(2000);

			// Wait for Google autocomplete suggestions
			By suggestionsLocator = By.cssSelector("ul[role='listbox'] li");

			List<WebElement> autoSuggestions = wait
					.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(suggestionsLocator));

			// Print and select the required suggestion
			for (WebElement element : autoSuggestions) {

				String suggestionText = element.getText().trim();

				System.out.println(suggestionText);

				if (suggestionText.equalsIgnoreCase("selenium webdriver")) {

					Thread.sleep(2000);

					element.click();

					System.out.println("Selected suggestion: " + suggestionText);

					break;
				}
			}

			Thread.sleep(2000);

		} finally {
			driver.quit();
		}
	}
}
