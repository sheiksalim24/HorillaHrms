package com.horilla.automation.base;

import com.horilla.automation.utils.ConfigReader;
import com.horilla.automation.utils.DirectoryUtils;
import com.horilla.automation.utils.ExtentReportManager;
import com.horilla.automation.utils.DriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.lang.reflect.Method;

public class BaseTestWithClassLevelBrowser {
    
    protected WebDriver driver;
    protected static final Logger logger = LogManager.getLogger(BaseTestWithClassLevelBrowser.class);
    protected ConfigReader configReader;
    
    @BeforeSuite
    public void beforeSuite() {
        logger.info("Starting test execution");
        DirectoryUtils.ensureRequiredDirectories();
        ExtentReportManager.initReports();
        configReader = new ConfigReader();
    }
    
    @BeforeClass
    public void beforeClass() {
        logger.info("Starting test class: " + this.getClass().getSimpleName());
        
        // Initialize configReader if it's null
        if (configReader == null) {
            logger.warn("ConfigReader was null, initializing it now...");
            configReader = new ConfigReader();
        }
        
        // Start browser once per class
        driver = DriverManager.getDriver(configReader.getBrowser());
        driver.get(configReader.getAppUrl());
        
        ExtentReportManager.logInfo("Browser launched for class: " + this.getClass().getSimpleName());
        logger.info("Browser launched and navigated to: " + configReader.getAppUrl());
    }
    
    @BeforeMethod
    public void beforeMethod(Method method) {
        logger.info("Starting test: " + method.getName());
        ExtentReportManager.createTest(method.getName(), method.getDeclaringClass().getSimpleName());
        ExtentReportManager.logInfo("Test started: " + method.getName());
    }
    
    @AfterMethod
    public void afterMethod(ITestResult result) {
        try {
            if (result.getStatus() == ITestResult.FAILURE) {
                String errorMessage = result.getThrowable() != null ? result.getThrowable().getMessage() : "Unknown error";
                ExtentReportManager.logFail("Test failed: " + errorMessage);
                // Take screenshot if driver session is still active
                if (driver != null && isDriverSessionActive()) {
                    ExtentReportManager.attachScreenshot(driver);
                }
            } else if (result.getStatus() == ITestResult.SUCCESS) {
                ExtentReportManager.logPass("Test passed successfully");
            } else if (result.getStatus() == ITestResult.SKIP) {
                String skipMessage = result.getThrowable() != null ? result.getThrowable().getMessage() : "Test skipped";
                ExtentReportManager.logSkip("Test skipped: " + skipMessage);
            }
        } catch (Exception e) {
            logger.warn("Error in afterMethod: " + e.getMessage());
        }
        
        logger.info("Test completed: " + result.getMethod().getMethodName());
    }
    
    @AfterClass
    public void afterClass() {
        logger.info("Finishing test class: " + this.getClass().getSimpleName());
        
        // Close browser after all tests in class are complete
        if (driver != null) {
            try {
                DriverManager.quitDriver();
                ExtentReportManager.logInfo("Browser closed for class: " + this.getClass().getSimpleName());
            } catch (Exception e) {
                logger.warn("Error closing browser: " + e.getMessage());
            }
        }
    }
    
    private boolean isDriverSessionActive() {
        try {
            if (driver != null) {
                driver.getCurrentUrl();
                return true;
            }
        } catch (Exception e) {
            logger.warn("Driver session is not active: " + e.getMessage());
        }
        return false;
    }
    
    @AfterSuite
    public void afterSuite() {
        ExtentReportManager.flushReports();
        logger.info("Test execution completed");
        
        // Automatically open the HTML report
        ExtentReportManager.openReport();
    }
    
    protected void refreshPage() {
        try {
            if (driver != null && isDriverSessionActive()) {
                driver.navigate().refresh();
                safeWait(2000);
            }
        } catch (Exception e) {
            logger.warn("Error refreshing page: " + e.getMessage());
        }
    }
    
    protected void navigateToHomePage() {
        try {
            if (driver != null && isDriverSessionActive()) {
                driver.get(configReader.getAppUrl());
                safeWait(2000);
            }
        } catch (Exception e) {
            logger.warn("Error navigating to home page: " + e.getMessage());
        }
    }
    
    protected void safeWait(int milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            logger.warn("Wait interrupted");
        }
    }
    
    protected void waitForPageLoad() {
        safeWait(2000);
    }
}