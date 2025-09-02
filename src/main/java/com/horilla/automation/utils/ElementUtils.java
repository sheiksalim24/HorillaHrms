package com.horilla.automation.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.List;

public class ElementUtils {
    
    private static final Logger logger = LogManager.getLogger(ElementUtils.class);
    
    private ElementUtils() {
        // Utility class
    }
    
    public static void safeClick(WebDriver driver, WebElement element) {
        try {
            WaitUtils.waitForCondition(driver, d -> element.isDisplayed() && element.isEnabled(), 10);
            element.click();
        } catch (Exception e) {
            logger.warn("Regular click failed, trying JavaScript click: " + e.getMessage());
            jsClick(driver, element);
        }
    }
    
    public static void jsClick(WebDriver driver, WebElement element) {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].click();", element);
            logger.debug("JavaScript click executed successfully");
        } catch (Exception e) {
            logger.error("JavaScript click failed: " + e.getMessage());
            throw new RuntimeException("Both regular and JS click failed", e);
        }
    }
    
    public static void safeType(WebDriver driver, WebElement element, String text) {
        try {
            WaitUtils.waitForCondition(driver, d -> element.isDisplayed() && element.isEnabled(), 10);
            element.clear();
            element.sendKeys(text);
        } catch (Exception e) {
            logger.error("Failed to type text: " + e.getMessage());
            throw new RuntimeException("Failed to type: " + text, e);
        }
    }
    
    public static String safeGetText(WebElement element) {
        try {
            String text = element.getText();
            if (text == null || text.trim().isEmpty()) {
                text = element.getAttribute("value");
            }
            if (text == null || text.trim().isEmpty()) {
                text = element.getAttribute("innerText");
            }
            return text != null ? text : "";
        } catch (Exception e) {
            logger.warn("Failed to get text: " + e.getMessage());
            return "";
        }
    }
    
    public static boolean isElementDisplayed(WebElement element) {
        try {
            return element != null && element.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    public static boolean isElementEnabled(WebElement element) {
        try {
            return element != null && element.isEnabled();
        } catch (Exception e) {
            return false;
        }
    }
    
    public static void scrollToElement(WebDriver driver, WebElement element) {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", element);
        } catch (Exception e) {
            logger.warn("Failed to scroll to element: " + e.getMessage());
        }
    }
    
    public static void highlightElement(WebDriver driver, WebElement element) {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].style.border='3px solid red'", element);
        } catch (Exception e) {
            logger.debug("Failed to highlight element: " + e.getMessage());
        }
    }
    
    public static void hoverOverElement(WebDriver driver, WebElement element) {
        try {
            Actions actions = new Actions(driver);
            actions.moveToElement(element).perform();
        } catch (Exception e) {
            logger.warn("Failed to hover over element: " + e.getMessage());
        }
    }
    
    public static WebElement findElementSafely(WebDriver driver, By locator) {
        try {
            List<WebElement> elements = driver.findElements(locator);
            return elements.isEmpty() ? null : elements.get(0);
        } catch (Exception e) {
            logger.debug("Element not found: " + locator);
            return null;
        }
    }
}