package com.project.utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.time.Duration;

public final class Driver {

    private Driver() {}

    // One WebDriver per thread for parallel-safe tests
    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    public static WebDriver get() {
        if (DRIVER.get() == null) {
            // Resolve browser: -Dbrowser > env BROWSER > config > "chrome"
            String browser = firstNonBlank(
                    System.getProperty("browser"),
                    System.getenv("BROWSER"),
                    ConfigurationReader.get("browser"),
                    "chrome"
            ).toLowerCase();

            // Resolve headless: -Dheadless > env HEADLESS > config > "false"
            String headlessRaw = firstNonBlank(
                    System.getProperty("headless"),
                    System.getenv("HEADLESS"),
                    ConfigurationReader.get("headless"),
                    "false"
            );
            boolean headless = Boolean.parseBoolean(headlessRaw);

            WebDriver driver;
            switch (browser) {
                case "chrome": {
                    ChromeOptions options = new ChromeOptions();
                    if (headless) options.addArguments("--headless=new");
                    options.addArguments("--start-maximized"); // ignored in headless
                    // Selenium Manager (built-in since 4.6+) resolves chromedriver automatically
                    driver = new ChromeDriver(options);
                    break;
                }
                case "firefox": {
                    FirefoxOptions options = new FirefoxOptions();
                    if (headless) options.addArguments("-headless");
                    driver = new FirefoxDriver(options);
                    break;
                }
                case "edge": {
                    EdgeOptions options = new EdgeOptions();
                    if (headless) options.addArguments("--headless=new");
                    driver = new EdgeDriver(options);
                    break;
                }
                case "ie":
                    // IE is deprecated/unsupported in Selenium 4. Use Edge or Edge IE mode on Windows.
                    throw new WebDriverException("Internet Explorer is deprecated. Use Edge (or Edge IE mode).");
                default:
                    throw new IllegalArgumentException("Unknown browser: " + browser);
            }

            // Selenium 4 timeouts use Duration
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
            driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
            driver.manage().timeouts().scriptTimeout(Duration.ofSeconds(30));

            // Maximize where applicable (no-op in headless)
            try { driver.manage().window().maximize(); } catch (Exception ignored) {}

            DRIVER.set(driver);
        }
        return DRIVER.get();
    }

    public static void closeDriver() {
        WebDriver driver = DRIVER.get();
        if (driver != null) {
            try {
                driver.quit();
            } finally {
                DRIVER.remove(); // prevents leaks in parallel runs
            }
        }
    }

    // ---------- helpers ----------

    private static String firstNonBlank(String... values) {
        if (values == null) return null;
        for (String v : values) {
            if (v != null && !v.isBlank()) {
                return v;
            }
        }
        return null;
    }
}
