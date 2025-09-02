package com.horilla.automation.base;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public abstract class BasePage {
    
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected static final Logger logger = LogManager.getLogger(BasePage.class);
    
    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }
    
    protected void waitForElementToBeVisible(WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
    }
    
    protected void waitForElementToBeClickable(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }
    
    protected void waitForElementToBePresent(By locator) {
        wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }
    
    protected void click(WebElement element) {
        try {
            waitForElementToBeClickable(element);
            element.click();
            logger.debug("Clicked on element: " + element.toString());
        } catch (Exception e) {
            logger.debug("Regular click failed, attempting JavaScript click: " + e.getMessage());
            try {
                clickWithJS(element);
                logger.debug("Successfully clicked element with JavaScript: " + element.toString());
            } catch (Exception jsException) {
                logger.error("Both regular and JavaScript click failed for element: " + element.toString() + ". Error: " + jsException.getMessage());
                throw new RuntimeException("Click failed on element: " + element.toString(), jsException);
            }
        }
    }
    
    protected void clickWithJS(WebElement element) {
        try {
            waitForElementToBeVisible(element);
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].click();", element);
            logger.info("Clicked element with JavaScript: " + element.toString());
        } catch (Exception e) {
            logger.error("Failed to click element with JavaScript: " + element.toString() + ". Error: " + e.getMessage());
            throw e;
        }
    }
    
    protected void type(WebElement element, String text) {
        waitForElementToBeVisible(element);
        element.clear();
        element.sendKeys(text);
        logger.debug("Typed '" + text + "' into element: " + element.toString());
    }
    
    protected String getText(WebElement element) {
        try {
            waitForElementToBeVisible(element);
            String text = element.getText();
            logger.info("Retrieved text '" + text + "' from element: " + element.toString());
            return text;
        } catch (Exception e) {
            logger.error("Failed to get text from element: " + element.toString() + ". Error: " + e.getMessage());
            throw e;
        }
    }
    
    protected void selectByVisibleText(WebElement dropdown, String text) {
        waitForElementToBeVisible(dropdown);
        Select select = new Select(dropdown);
        select.selectByVisibleText(text);
        logger.info("Selected '" + text + "' from dropdown");
    }
    
    protected void selectByValue(WebElement dropdown, String value) {
        waitForElementToBeVisible(dropdown);
        Select select = new Select(dropdown);
        select.selectByValue(value);
        logger.info("Selected value '" + value + "' from dropdown");
    }
    
    protected void scrollToElement(WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", element);
        logger.info("Scrolled to element: " + element.toString());
    }
    
    protected boolean isElementDisplayed(WebElement element) {
        try {
            return element.isDisplayed();
        } catch (Exception e) {
            logger.warn("Element not displayed: " + e.getMessage());
            return false;
        }
    }
    
    protected boolean waitForElementWithRetry(WebElement element, int retries) {
        for (int i = 0; i < retries; i++) {
            try {
                waitForElementToBeVisible(element);
                return true;
            } catch (Exception e) {
                logger.warn("Attempt " + (i + 1) + " failed to find element. Retrying...");
                if (i < retries - 1) {
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                        return false;
                    }
                }
            }
        }
        return false;
    }
    
    protected void waitForPageToLoad() {
        try {
            wait.until(webDriver -> {
                String readyState = (String) ((JavascriptExecutor) webDriver)
                    .executeScript("return document.readyState");
                return "complete".equals(readyState);
            });
        } catch (Exception e) {
            logger.warn("Page load timeout, continuing anyway: " + e.getMessage());
        }
    }
    
    protected List<WebElement> getElements(By locator) {
        return driver.findElements(locator);
    }
}