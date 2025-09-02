package com.horilla.automation.base;

import com.horilla.automation.utils.ConfigReader;
import com.horilla.automation.utils.DirectoryUtils;
import com.horilla.automation.utils.ExtentReportManager;
import com.horilla.automation.utils.DriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import java.lang.reflect.Method;

public class BaseTest {
    
    protected WebDriver driver;
    protected static final Logger logger = LogManager.getLogger(BaseTest.class);
    protected ConfigReader configReader;
    
    @BeforeSuite
    public void beforeSuite() {
        logger.info("Starting test execution");
        DirectoryUtils.ensureRequiredDirectories();
        ExtentReportManager.initReports();
        configReader = new ConfigReader();
        
        // Create a test suite for this execution run
        String suiteName = "Test Execution Suite";
        ExtentReportManager.createTestSuite(suiteName);
        logger.info("Created test suite: " + suiteName);
    }
    
    @BeforeMethod
    public void beforeMethod(Method method) {
        logger.info("Starting test: " + method.getName());
        
        // Initialize configReader if it's null (in case @BeforeSuite wasn't called)
        if (configReader == null) {
            logger.warn("ConfigReader was null, initializing it now...");
            configReader = new ConfigReader();
            ExtentReportManager.initReports();
        }
        
        ExtentReportManager.createTest(method.getName(), method.getDeclaringClass().getSimpleName());
        
        driver = DriverManager.getDriver(configReader.getBrowser());
        driver.get(configReader.getAppUrl());
        
        ExtentReportManager.logInfo("Browser launched and navigated to: " + configReader.getAppUrl());
    }
    
    @AfterMethod
    public void afterMethod(ITestResult result) {
        try {
            if (result.getStatus() == ITestResult.FAILURE) {
                String errorMessage = result.getThrowable() != null ? result.getThrowable().getMessage() : "Unknown error";
                ExtentReportManager.logFail("Test failed: " + errorMessage);
                // Only take screenshot if driver session is still active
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
        } finally {
            try {
                DriverManager.quitDriver();
            } catch (Exception e) {
                logger.warn("Error quitting driver: " + e.getMessage());
            }
            logger.info("Test completed: " + result.getMethod().getMethodName());
        }
    }
    
    private boolean isDriverSessionActive() {
        try {
            if (driver != null) {
                driver.getCurrentUrl();
                return true;
            }
        } catch (Exception e) {
            logger.debug("Driver session is not active: " + e.getMessage());
        }
        return false;
    }
    
    @AfterSuite
    public void afterSuite() {
        // Finish the current test suite
        ExtentReportManager.finishTestSuite();
        ExtentReportManager.flushReports();
        logger.info("Test execution completed");
        
        // Automatically open the HTML report
        ExtentReportManager.openReport();
    }
}