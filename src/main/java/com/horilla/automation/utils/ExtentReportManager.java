package com.horilla.automation.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ExtentReportManager {
    
    private static volatile ExtentReports extent;
    private static final ThreadLocal<ExtentTest> test = new ThreadLocal<>();
    private static volatile ConfigReader configReader;
    private static volatile String reportPath;
    private static volatile ExtentTest currentSuite;
    
    public static void initReports() {
        if (extent == null) {
            synchronized (ExtentReportManager.class) {
                if (extent == null) {
                    initConfigReader();
                    // Ensure report directory exists
                    File reportDir = new File(configReader.getExtentReportPath());
                    if (!reportDir.exists()) {
                        reportDir.mkdirs();
                    }
            
                    // Use single file name without timestamp for continuous updates
                    reportPath = configReader.getExtentReportPath() + 
                                configReader.getExtentReportName() + ".html";
            
                    ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);
                    sparkReporter.config().setDocumentTitle("Horilla HRMS Automation Report");
                    sparkReporter.config().setReportName("Recruitment Module Test Results - Continuous Updates");
                    sparkReporter.config().setTheme(Theme.STANDARD);
                    sparkReporter.config().setTimeStampFormat("MMM dd, yyyy HH:mm:ss");
            
                    extent = new ExtentReports();
                    extent.attachReporter(sparkReporter);
            
                    extent.setSystemInfo("Application", "Horilla HRMS");
                    extent.setSystemInfo("Module", "Recruitment");
                    extent.setSystemInfo("Environment", "Test");
                    extent.setSystemInfo("Browser", configReader.getBrowser());
                    extent.setSystemInfo("OS", System.getProperty("os.name"));
                    extent.setSystemInfo("Java Version", System.getProperty("java.version"));
                    extent.setSystemInfo("User", System.getProperty("user.name"));
                    extent.setSystemInfo("Last Updated", getCurrentTimeStamp());
                }
            }
        } else {
            // Reset state for new run
            resetForNewRun();
            // Update system info for new run
            extent.setSystemInfo("Last Updated", getCurrentTimeStamp());
        }
    }
    
    private static void initConfigReader() {
        if (configReader == null) {
            configReader = new ConfigReader();
        }
    }
    
    public static void createTestSuite(String suiteName) {
        if (extent != null) {
            String formattedSuiteName = suiteName + " - Execution " + getCurrentTimeStamp();
            currentSuite = extent.createTest(formattedSuiteName);
            currentSuite.assignCategory("Test Suite");
            currentSuite.assignAuthor(System.getProperty("user.name"));
            currentSuite.info("Test suite started at: " + getCurrentTimeStamp());
            currentSuite.info("Suite Name: " + suiteName);
            currentSuite.info("Browser: " + (configReader != null ? configReader.getBrowser() : "Not specified"));
        }
    }
    
    public static void createTestSuiteFromContext(ITestContext context) {
        if (extent != null && context != null) {
            String suiteName = context.getSuite().getName();
            String testName = context.getName();
            String formattedSuiteName = suiteName + " - " + testName + " - " + getCurrentTimeStamp();
            currentSuite = extent.createTest(formattedSuiteName);
            currentSuite.assignCategory("TestNG Suite");
            currentSuite.assignAuthor(System.getProperty("user.name"));
            currentSuite.info("Test suite started at: " + getCurrentTimeStamp());
            currentSuite.info("Suite Name: " + suiteName);
            currentSuite.info("Test Name: " + testName);
            currentSuite.info("Browser: " + (configReader != null ? configReader.getBrowser() : "Not specified"));
        }
    }
    
    public static void createTest(String testName, String description) {
        ExtentTest extentTest;
        if (currentSuite != null) {
            extentTest = currentSuite.createNode(testName, description);
        } else {
            extentTest = extent.createTest(testName, description);
        }
        test.set(extentTest);
    }
    
    public static void logInfo(String message) {
        if (test.get() != null) {
            test.get().log(Status.INFO, message);
        }
    }
    
    public static void logPass(String message) {
        if (test.get() != null) {
            test.get().log(Status.PASS, message);
        }
    }
    
    public static void logFail(String message) {
        if (test.get() != null) {
            test.get().log(Status.FAIL, message);
        }
    }
    
    public static void logSkip(String message) {
        if (test.get() != null) {
            test.get().log(Status.SKIP, message);
        }
    }
    
    public static void logWarning(String message) {
        if (test.get() != null) {
            test.get().log(Status.WARNING, message);
        }
    }
    
    public static void attachScreenshot(WebDriver driver) {
        try {
            String screenshotPath = captureScreenshot(driver);
            if (test.get() != null) {
                test.get().fail("Screenshot",
                    MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
            }
        } catch (IOException e) {
            logFail("Failed to attach screenshot: " + e.getMessage());
        }
    }
    
    public static void attachScreenshotWithMessage(WebDriver driver, String message) {
        try {
            String screenshotPath = captureScreenshot(driver);
            if (test.get() != null) {
                test.get().info(message,
                    MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
            }
        } catch (IOException e) {
            logFail("Failed to attach screenshot: " + e.getMessage());
        }
    }
    
    private static String captureScreenshot(WebDriver driver) throws IOException {
        TakesScreenshot screenshot = (TakesScreenshot) driver;
        File sourceFile = screenshot.getScreenshotAs(OutputType.FILE);
        
        String screenshotDir = configReader.getScreenshotPath();
        File directory = new File(screenshotDir);
        if (!directory.exists()) {
            directory.mkdirs();
        }
        
        String screenshotName = "screenshot_" + getCurrentTimeStamp() + ".png";
        String screenshotPath = screenshotDir + screenshotName;
        File destFile = new File(screenshotPath);
        
        FileUtils.copyFile(sourceFile, destFile);
        return screenshotPath;
    }
    
    private static String getCurrentTimeStamp() {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");
        return now.format(formatter);
    }
    
    public static void finishTestSuite() {
        if (currentSuite != null) {
            currentSuite.info("Test suite finished at: " + getCurrentTimeStamp());
            currentSuite = null;
        }
    }
    
    public static void addTestSummary(String testName, int passed, int failed, int skipped) {
        if (currentSuite != null) {
            currentSuite.info("Test Summary for " + testName + ":");
            currentSuite.info("Passed: " + passed + " | Failed: " + failed + " | Skipped: " + skipped);
        }
    }
    
    public static void flushReports() {
        if (extent != null) {
            finishTestSuite();
            extent.flush();
            test.remove(); // Clean up ThreadLocal
            System.out.println("========================================");
            System.out.println("Test execution completed!");
            System.out.println("Report updated at: " + reportPath);
            System.out.println("========================================");
        }
    }
    
    public static void resetForNewRun() {
        test.remove();
        currentSuite = null;
    }
    
    public static String getReportPath() {
        return reportPath;
    }
    
    public static void openReport() {
        if (reportPath != null && new File(reportPath).exists()) {
            try {
                String os = System.getProperty("os.name").toLowerCase();
                if (os.contains("win")) {
                    // Windows
                    Runtime.getRuntime().exec("rundll32 url.dll,FileProtocolHandler " + reportPath);
                } else if (os.contains("mac")) {
                    // macOS
                    Runtime.getRuntime().exec("open " + reportPath);
                } else {
                    // Linux
                    Runtime.getRuntime().exec("xdg-open " + reportPath);
                }
                System.out.println("Opening report in default browser...");
            } catch (IOException e) {
                System.out.println("Could not open report automatically. Please open manually: " + reportPath);
            }
        }
    }
    
    public static ExtentTest getTest() {
        return test.get();
    }
}