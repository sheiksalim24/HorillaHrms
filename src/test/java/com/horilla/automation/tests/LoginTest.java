package com.horilla.automation.tests;

import com.horilla.automation.base.BaseTest;
import com.horilla.automation.pages.DashboardPage;
import com.horilla.automation.pages.LoginPage;
import com.horilla.automation.utils.ExtentReportManager;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {
    
    private LoginPage loginPage;
    private DashboardPage dashboardPage;
    
    @Test(priority = 1, description = "Verify successful login with valid credentials")
    public void testValidLogin() {
        loginPage = new LoginPage(driver);
        dashboardPage = new DashboardPage(driver);
        
        ExtentReportManager.logInfo("Starting valid login test");
        
        loginPage.login("admin", "admin");
        
        boolean isDashboardDisplayed = dashboardPage.isDashboardDisplayed();
        Assert.assertTrue(isDashboardDisplayed, "Dashboard should be displayed after valid login");
        
        ExtentReportManager.logInfo("✓ Login successful - dashboard displayed");
        
        ExtentReportManager.logPass("Valid login test completed successfully");
    }
    
    @Test(priority = 2, description = "Verify login fails with invalid credentials")
    public void testInvalidLogin() {
        loginPage = new LoginPage(driver);
        
        ExtentReportManager.logInfo("Starting invalid login test");
        
        loginPage.login("invaliduser", "invalidpass");
        
        // Check if login failed (should still be on login page or show error)
        boolean loginFailed = !loginPage.isLoginSuccessful() || loginPage.waitForErrorMessage(5);
        
        Assert.assertTrue(loginFailed, "Login should fail with invalid credentials");
        ExtentReportManager.logInfo("✓ Login correctly failed with invalid credentials");
        
        ExtentReportManager.logPass("Invalid login test completed successfully");
    }
    
    @Test(priority = 3, description = "Verify login with empty credentials")
    public void testEmptyCredentialsLogin() {
        loginPage = new LoginPage(driver);
        
        ExtentReportManager.logInfo("Starting empty credentials login test");
        
        loginPage.login("", "");
        
        // Check if login failed (should still be on login page or show error)
        boolean loginFailed = !loginPage.isLoginSuccessful() || loginPage.waitForErrorMessage(5);
        
        Assert.assertTrue(loginFailed, "Login should fail with empty credentials");
        ExtentReportManager.logInfo("✓ Login correctly failed with empty credentials");
        
        ExtentReportManager.logPass("Empty credentials login test completed successfully");
    }
    
    @Test(priority = 4, description = "Verify login with specific test data")
    public void testLoginWithSpecificData() {
        loginPage = new LoginPage(driver);
        dashboardPage = new DashboardPage(driver);
        
        ExtentReportManager.logInfo("Testing login with specific data");
        
        loginPage.login("admin", "admin");
        
        boolean isDashboardDisplayed = dashboardPage.isDashboardDisplayed();
        Assert.assertTrue(isDashboardDisplayed, "Dashboard should be displayed after login with specific data");
        
        ExtentReportManager.logInfo("✓ Login successful with specific data");
        
        ExtentReportManager.logPass("Login test with specific data completed");
    }
}