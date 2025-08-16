package com.blankfactor.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class RetirementWealthPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    public RetirementWealthPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }
    
    public void i_scroll_to_pi_section(WebDriver driver) {
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	
		 WebElement section  = driver.findElement(By.xpath("//div[contains(@class, \"cards-grid-slider-wrapper\")]/div[contains(@class, \"container\")]/div[contains(@class, \"swiper-wrapper\")]"));
		    
	     WebElement container = driver.findElement(By.cssSelector("body > div.template-wrapper > div.content.page-content.page-life-sciences > div > div > div.cards-grid-slider-wrapper > div"));
	     ((JavascriptExecutor) driver).executeScript("arguments[0].scrollTop = arguments[1];", container, section.getLocation().y);
	    
	}
    
    public void hover_3rd_tile_sesion() {
        // Hover 3rd_tile_sesion
        By third_tile_sesion = By.xpath("//div[contains(@class, \"cards-grid-slider-wrapper\")]/div[contains(@class, \"container\")]/div[contains(@class, \"swiper-wrapper\")]");
        WebElement card_front = wait.until(ExpectedConditions.elementToBeClickable(third_tile_sesion));
        new Actions(driver).moveToElement(card_front).pause(Duration.ofMillis(300)).perform();
        
    }

    public String captureThirdTileText() {
    	
    	By tiles= By.xpath("//body[contains(@class, \"wp-singular\")]/div[contains(@class, \"template-wrapper\")]/div[contains(@class, \"content\")]/div[contains(@class, \"content-blocks\")]/div[contains(@class, \"acf-block\")]/div[contains(@class, \"cards-grid-slider-wrapper\")]/div[contains(@class, \"container\")]/div[contains(@class, \"swiper-wrapper\")]/div[contains(@class, \"swiper-slide\")]/div[contains(@class, \"card-wrapper\")]/div[contains(@class, \"flip-card-inner\")]/div[contains(@class, \"flip-card-back\")]/div[contains(@class, \"card-text\")]"
    			);
    	//WebElement tiles = wait.until(ExpectedConditions.elementToBeClickable(card));
              
    	//By tiles = By.xpath("//h2[contains(.,'Powering') or contains(.,'retirement services')]/ancestor::section[1]//div[contains(@class,'card') or contains(@class,'tile') or @role='listitem' or self::li]");
        List<WebElement> list = driver.findElements(tiles);
        if (list.size() >= 3) {
            WebElement third = list.get(2);
            new Actions(driver).moveToElement(third).pause(Duration.ofMillis(400)).perform();
            // try revealing hidden text on hover
            try {
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", third);
            } catch (Exception ignored) {}
            String text = third.getText().trim();
            System.out.println("Third tile text: " + text);
            return text;
        } else {
            throw new NoSuchElementException("Could not locate at least 3 tiles under the section");
        }
        
    }

    public void clickLetsGetStartedAtBottom() {
        // Scroll to bottom and click button
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
        By cta = By.xpath("//a[.//span[contains(.,concat('Let',\"'\",'s get started'))]]"
        	    + " | //a[contains(.,concat('Let',\"'\",'s get started'))]"
        	    + " | //button[contains(.,concat('Let',\"'\",'s get started'))]");
        wait.until(ExpectedConditions.elementToBeClickable(cta)).click();
    }
}
