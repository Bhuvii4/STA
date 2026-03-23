package com.banking.base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

/**
 * ╔══════════════════════════════════════════════════════════════╗
 * ║                        BaseClass                            ║
 * ╠══════════════════════════════════════════════════════════════╣
 * ║  Central setup/teardown class that every test class extends.║
 * ║                                                             ║
 * ║  Responsibilities:                                          ║
 * ║   • Configures WebDriverManager to auto-download the        ║
 * ║     correct ChromeDriver binary.                            ║
 * ║   • Launches Chrome with sensible defaults (maximized,      ║
 * ║     implicit wait).                                         ║
 * ║   • Provides a shared WebDriverWait for explicit waits.     ║
 * ║   • Tears down the browser after every test method.         ║
 * ╚══════════════════════════════════════════════════════════════╝
 */
public class BaseClass {

    // ── Shared WebDriver instance (accessible by all page objects & tests) ──
    protected WebDriver driver;

    // ── Explicit wait helper (10-second timeout) ──
    protected WebDriverWait wait;

    // ── The base URL of the application under test ──
    // Change this to the actual Banking Portal URL when running against a real environment.
    protected static final String BASE_URL = "https://www.demo.guru99.com/V4/";

    /**
     * @BeforeMethod – Runs before every @Test method.
     *
     * 1. Uses WebDriverManager to set up ChromeDriver automatically.
     * 2. Creates a ChromeDriver instance with common options.
     * 3. Maximizes the browser window.
     * 4. Sets an implicit wait of 10 seconds.
     * 5. Initializes a WebDriverWait (explicit) of 10 seconds.
     * 6. Navigates to the banking portal's base URL.
     */
    @BeforeMethod
    public void setUp() {
        // ── Step 1: Auto-manage ChromeDriver binary ──
        WebDriverManager.chromedriver().setup();

        // ── Step 2: Configure Chrome options ──
        ChromeOptions options = new ChromeOptions();
        // Uncomment the line below to run in headless mode (no visible browser):
        // options.addArguments("--headless=new");
        options.addArguments("--disable-notifications");   // suppress pop-ups
        options.addArguments("--start-maximized");         // start maximized

        // ── Step 3: Launch Chrome ──
        driver = new ChromeDriver(options);

        // ── Step 4: Implicit wait – WebDriver polls the DOM for up to 10 s ──
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // ── Step 5: Explicit wait helper ──
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // ── Step 6: Navigate to the banking portal ──
        driver.get(BASE_URL);
    }

    /**
     * @AfterMethod – Runs after every @Test method.
     *
     * Closes the browser and releases resources to ensure a clean
     * state for the next test.
     */
    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();  // quit() closes all windows AND ends the WebDriver session
        }
    }
}
