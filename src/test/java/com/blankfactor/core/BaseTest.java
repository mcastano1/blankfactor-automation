package com.blankfactor.core;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class BaseTest {
    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    public static void start() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        // comment headless if you want to see the browser
        if (System.getProperty("headless", "true").equalsIgnoreCase("true")) {
            //options.addArguments("--headless=new");
        }
        options.addArguments("--window-size=1920,1080");
        DRIVER.set(new ChromeDriver(options));
    }

    public static WebDriver driver() {
        return DRIVER.get();
    }

    public static void stop() {
        if (DRIVER.get() != null) {
            DRIVER.get().quit();
            DRIVER.remove();
        }
    }
}
