# SeleniumWebdriver

Collection of hands-on **Selenium WebDriver** learning programs and browser automation examples written in **Java 25** and managed with **Maven**.

## Overview & Purpose

This project serves as a topic-organized reference repository for practicing Selenium WebDriver APIs, locator strategies, waits, browser interactions, and core automation commands.

## Technology Stack

| Component | Version |
| --- | --- |
| Java | 25 (maven.compiler.release = 25) |
| Build Tool | Maven |
| Selenium WebDriver | 4.52.0 |
| WebDriverManager | 6.3.3 |
| SLF4J Simple | 2.0.17 |
| TestNG | 7.11.0 (test scope) |
| Apache Commons IO | 2.19.0 |

## Java 25 Setup

- Requires **JDK 25** (Eclipse Temurin JDK `25.0.5.1+2-LTS` verified).
- `pom.xml` uses `<maven.compiler.release>25</maven.compiler.release>` and UTF-8 source encoding.
- In Eclipse, ensure the project uses **JavaSE-25** (`Window → Preferences → Java → Installed JREs` / `Execution Environments → JavaSE-25`).

## Directory & Package Structure

The repository contains **199 Java files** organized into **23 topic packages** under `src/test/java/` (there are no Java source files in `src/main/java/`):

- `197` classes contain `public static void main(String[] args)`.
- `2` classes use TestNG `@Test` annotations (`ScreenShot/ScriptFailScreenshots.java` and `ScreenShot/TakeMoreScreenshots.java`).

| Package | Files | Topic / Examples Covered |
| --- | ---: | --- |
| Alert_and_PopUp | 4 | JavaScript alerts, confirms, prompts, authenticated popups |
| Basics | 13 | Element lookup, Shadow DOM, WebDriverManager, core basics |
| BrowserTypes | 3 | Chrome, Firefox, and Edge launch examples |
| CheckBox | 5 | Single and multiple checkbox selection |
| Cookies | 9 | Adding, reading, and deleting browser cookies |
| DatePicker | 2 | Date-picker / calendar interactions |
| DownloadFiles | 7 | File download workflows |
| DropDown | 11 | HTML select, custom, and jQuery dropdowns |
| Frames | 5 | Frame and nested frame switching |
| JavaScriptExecuter | 9 | DOM and script execution via JavascriptExecutor |
| KeyboardOperations | 2 | Keyboard actions and key combinations |
| Links | 3 | Link discovery and navigation |
| Locators | 8 | ID, class, CSS, XPath, and attribute locators |
| MouseOperations | 6 | Hover, drag-and-drop, right-click, double-click |
| ScreenShot | 5 | Full-page, section, and element screenshots (includes 2 TestNG classes) |
| Scroll | 6 | Page and element scrolling |
| Sel_Commands | 71 | Focused demonstrations of individual WebDriver commands |
| Slider | 2 | Slider interaction and Actions vs Action |
| Table | 4 | Static and dynamic web table handling |
| URL_Links | 4 | New tabs, element size/location, tooltips |
| Waits | 8 | Implicit, explicit, and fluent waits |
| WindowHandling | 4 | Window and tab switching |
| XpathAxes | 8 | XPath axes (ancestor, child, descendant, following, following-sibling, parent, preceding, preceding-sibling) |

## Browser & WebDriver Setup

- **Selenium Manager (automatic):** Examples using `new ChromeDriver()` without setting a driver system property rely on Selenium `4.52.0` to resolve the browser driver automatically.
- **WebDriverManager:** `172` files reference `io.github.bonigarcia.wdm.WebDriverManager` (`6.3.3`) for browser driver setup (Chrome, Firefox, Edge).
- **Local browser requirement:** Chrome (and Firefox/Edge for cross-browser examples) must be installed locally.

## Importing & Running in Eclipse

1. Open Eclipse and choose **File → Import → Maven → Existing Maven Projects**.
2. Select the `SeleniumWebdriver` root folder and finish the import.
3. Run **Maven → Update Project** if dependencies need to be synced.
4. Execute examples:
   - For classes with `main(String[] args)`: right-click the file → **Run As → Java Application**.
   - For TestNG classes (`ScreenShot/ScriptFailScreenshots.java`, `ScreenShot/TakeMoreScreenshots.java`): right-click → **Run As → TestNG Test**.

## Maven Build / Compile Check

From the project root (requires standalone Maven CLI):

```powershell
mvn test-compile
```

*(Because almost all classes are standalone `main()` programs and there is no `testng.xml` suite file, `mvn test` is not configured as a full suite runner.)*

## Current Scope & Limitations

- **Practice/learning repository:** Designed for running individual examples rather than as a unified production test suite.
- **No `testng.xml` or `src/main/java` framework layer:** Test orchestration, Page Objects, and shared driver factories are maintained separately in `Selenium_Cucumber_Framework`.
- **Legacy hardcoded paths:** `27` older files contain hardcoded local paths (e.g., `webdriver.chrome.driver`, `C:\Testing Softwares\...`, or `OneDrive\Desktop\...`) and will need updating before running on a new machine. These include examples under `Basics/`, `BrowserTypes/`, `DatePicker/`, `Frames/`, `JavaScriptExecuter/`, `KeyboardOperations/`, `ScreenShot/`, `Sel_Commands/`, `Waits/`, and `XpathAxes/`.
- **CDP version notice:** With Chrome 159 and Selenium `4.52.0`, Selenium logs a non-blocking fallback warning to CDP 156.

*This README is an initial baseline and can be expanded as new examples and updates are added.*
