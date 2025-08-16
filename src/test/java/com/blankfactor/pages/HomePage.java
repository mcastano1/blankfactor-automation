package com.blankfactor.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import org.openqa.selenium.JavascriptExecutor;


public class HomePage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void open() {
        driver.get("https://blankfactor.com/");
    }

    public void acceptCookiesIfPresent() {
        // Common patterns for cookie banners
        By acceptBtn = By.xpath("//button[contains(.,'Accept') or contains(.,'I agree') or contains(.,'Got it')]");
        try {
            WebElement btn = wait.until(ExpectedConditions.presenceOfElementLocated(acceptBtn));
            if (btn.isDisplayed()) btn.click();
        } catch (Exception ignored) {}
    }

    public void openIndustriesRetirementAndWealth() {
        // Hover Industries, then click Retirement and Wealth
        By industriesMenu = By.xpath("//nav//a[contains(.,'Industries')]");
        WebElement menu = wait.until(ExpectedConditions.elementToBeClickable(industriesMenu));
        new Actions(driver).moveToElement(menu).pause(Duration.ofMillis(300)).perform();
        By retirementLink = By.xpath("//*[@id=\"menu-item-4871\"]/div/div/div/div/div/div/div[4]/a/div[2]/h6");
        wait.until(ExpectedConditions.elementToBeClickable(retirementLink)).click();
    }

	
}
