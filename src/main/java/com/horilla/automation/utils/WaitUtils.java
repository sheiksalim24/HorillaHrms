package com.horilla.automation.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.time.Duration;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;

public class WaitUtils {
    
    private static final Logger logger = LogManager.getLogger(WaitUtils.class);
    private static final int DEFAULT_TIMEOUT = 10;
    private static final int DEFAULT_POLLING = 500;
    
    private WaitUtils() {
        // Utility class - prevent instantiation
    }
    
    public static FluentWait<WebDriver> getFluentWait(WebDriver driver, int timeoutInSeconds) {
        try {
            return new FluentWait<>(driver)
                    .withTimeout(Duration.ofSeconds(timeoutInSeconds))
                    .pollingEvery(Duration.ofMillis(DEFAULT_POLLING))
                    .ignoring(NoSuchElementException.class)
                    .ignoring(StaleElementReferenceException.class)
                    .ignoring(TimeoutException.class);
        } catch (Exception e) {
            logger.error("Error creating FluentWait: {}", e.getMessage());
            // Fallback with alternative approach
            return new FluentWait<>(driver)
                    .withTimeout(Duration.ofSeconds(timeoutInSeconds))
                    .pollingEvery(Duration.ofSeconds(1))
                    .ignoring(NoSuchElementException.class)
                    .ignoring(StaleElementReferenceException.class);
        }
    }
    
    public static FluentWait<WebDriver> getFluentWait(WebDriver driver) {
        return getFluentWait(driver, DEFAULT_TIMEOUT);
    }
    
    public static WebElement waitForElementToBeVisible(WebDriver driver, By locator, int timeout) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
            return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        } catch (TimeoutException e) {
            logger.error("Element not visible within {} seconds: {}", timeout, locator);
            throw new RuntimeException("Element not visible: " + locator, e);
        } catch (Exception e) {
            logger.error("Error waiting for element to be visible: {} - {}", locator, e.getMessage());
            throw e;
        }
    }
    
    public static WebElement waitForElementToBeClickable(WebDriver driver, By locator, int timeout) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
            return wait.until(ExpectedConditions.elementToBeClickable(locator));
        } catch (TimeoutException e) {
            logger.error("Element not clickable within {} seconds: {}", timeout, locator);
            throw new RuntimeException("Element not clickable: " + locator, e);
        } catch (Exception e) {
            logger.error("Error waiting for element to be clickable: {} - {}", locator, e.getMessage());
            throw e;
        }
    }
    
    public static boolean waitForElementToBeInvisible(WebDriver driver, By locator, int timeout) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
            return wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
        } catch (TimeoutException e) {
            logger.warn("Element still visible after {} seconds: {}", timeout, locator);
            return false;
        } catch (Exception e) {
            logger.warn("Error checking element invisibility: {} - {}", locator, e.getMessage());
            return false;
        }
    }
    
    public static <T> T waitForCondition(WebDriver driver, Function<WebDriver, T> condition, int timeout) {
        try {
            return getFluentWait(driver, timeout).until(condition);
        } catch (TimeoutException e) {
            logger.error("Condition not met within {} seconds", timeout);
            throw new RuntimeException("Wait condition timeout after " + timeout + " seconds", e);
        }
    }
    
    public static void waitForPageToLoad(WebDriver driver, int timeout) {
        try {
            waitForCondition(driver, 
                webDriver -> {
                    try {
                        String readyState = (String) ((JavascriptExecutor) webDriver)
                            .executeScript("return document.readyState");
                        return "complete".equals(readyState);
                    } catch (Exception e) {
                        logger.debug("Error checking page ready state: {}", e.getMessage());
                        return false;
                    }
                }, 
                timeout);
        } catch (Exception e) {
            logger.warn("Page load wait failed after {} seconds: {}", timeout, e.getMessage());
            // Don't throw exception, just log warning as page might still be usable
        }
    }
    
    public static void waitForPageToLoad(WebDriver driver) {
        waitForPageToLoad(driver, DEFAULT_TIMEOUT);
    }
    
    public static WebElement waitForElementPresence(WebDriver driver, By locator, int timeout) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
            return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        } catch (TimeoutException e) {
            logger.error("Element not present within {} seconds: {}", timeout, locator);
            throw new RuntimeException("Element not present: " + locator, e);
        } catch (Exception e) {
            logger.error("Error waiting for element presence: {} - {}", locator, e.getMessage());
            throw e;
        }
    }
    
    public static WebElement waitForElementToBeClickable(WebDriver driver, WebElement element, int timeout) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
            return wait.until(ExpectedConditions.elementToBeClickable(element));
        } catch (TimeoutException e) {
            logger.error("Element not clickable within {} seconds: {}", timeout, element);
            throw new RuntimeException("Element not clickable: " + element, e);
        } catch (Exception e) {
            logger.error("Error waiting for element to be clickable: {} - {}", element, e.getMessage());
            throw e;
        }
    }
    
    public static boolean waitForTextToBePresentInElement(WebDriver driver, By locator, String text, int timeout) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
            return wait.until(ExpectedConditions.textToBePresentInElementLocated(locator, text));
        } catch (TimeoutException e) {
            logger.warn("Text '{}' not present in element {} within {} seconds", text, locator, timeout);
            return false;
        } catch (Exception e) {
            logger.error("Error waiting for text in element: {} - {}", locator, e.getMessage());
            return false;
        }
    }
}