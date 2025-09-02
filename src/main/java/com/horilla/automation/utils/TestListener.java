package com.horilla.automation.utils;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {
    
    @Override
    public void onStart(ITestContext context) {
        ExtentReportManager.initReports();
        ExtentReportManager.createTestSuiteFromContext(context);
    }
    
    @Override
    public void onFinish(ITestContext context) {
        // Add test summary
        int passed = context.getPassedTests().size();
        int failed = context.getFailedTests().size();
        int skipped = context.getSkippedTests().size();
        
        ExtentReportManager.addTestSummary(context.getName(), passed, failed, skipped);
        ExtentReportManager.finishTestSuite();
    }
    
    @Override
    public void onTestStart(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        String testClass = result.getTestClass().getName();
        ExtentReportManager.createTest(testName, "Test class: " + testClass);
        ExtentReportManager.logInfo("Test started: " + testName);
    }
    
    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentReportManager.logPass("Test passed: " + result.getMethod().getMethodName());
    }
    
    @Override
    public void onTestFailure(ITestResult result) {
        ExtentReportManager.logFail("Test failed: " + result.getMethod().getMethodName());
        if (result.getThrowable() != null) {
            ExtentReportManager.logFail("Failure reason: " + result.getThrowable().getMessage());
        }
        
        if (DriverManager.getCurrentDriver() != null) {
            ExtentReportManager.attachScreenshot(DriverManager.getCurrentDriver());
        }
    }
    
    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentReportManager.logSkip("Test skipped: " + result.getMethod().getMethodName());
        if (result.getThrowable() != null) {
            ExtentReportManager.logSkip("Skip reason: " + result.getThrowable().getMessage());
        }
    }
}