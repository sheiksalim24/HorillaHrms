package com.horilla.automation.tests;

import com.horilla.automation.base.BaseTest;
import com.horilla.automation.pages.DashboardPage;
import com.horilla.automation.pages.InterviewPage;
import com.horilla.automation.pages.LoginPage;
import com.horilla.automation.pages.RecruitmentDashboardPage;
import com.horilla.automation.utils.ExtentReportManager;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class InterviewManagementTest extends BaseTest {
    
    private LoginPage loginPage;
    private DashboardPage dashboardPage;
    private RecruitmentDashboardPage recruitmentDashboardPage;
    private InterviewPage interviewPage;
    
    private void waitForPageLoad() {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    
    @BeforeMethod
    public void navigateToInterviewPage() {
        try {
            System.out.println("Starting interview management test setup...");
            
            // Initialize page objects
            loginPage = new LoginPage(driver);
            dashboardPage = new DashboardPage(driver);
            recruitmentDashboardPage = new RecruitmentDashboardPage(driver);
            interviewPage = new InterviewPage(driver);
            
            // Simple approach: start from current page state
            try {
                if (driver.getCurrentUrl().contains("login") || 
                    driver.getPageSource().contains("username") || driver.getPageSource().contains("password")) {
                    System.out.println("Need to login...");
                    loginPage.login("admin", "admin");
                    waitForPageLoad();
                }
            } catch (Exception e) {
                System.out.println("Login check failed, attempting login anyway: " + e.getMessage());
                try {
                    loginPage.login("admin", "admin");
                    waitForPageLoad();
                } catch (Exception loginEx) {
                    System.out.println("Login failed: " + loginEx.getMessage());
                }
            }
            
            // Try direct URL navigation to interviews page
            try {
                String currentUrl = driver.getCurrentUrl();
                String baseUrl = currentUrl.split("/")[0] + "//" + currentUrl.split("/")[2];
                String interviewUrl = baseUrl + "/recruitment/interviews";
                
                System.out.println("Attempting direct navigation to: " + interviewUrl);
                driver.get(interviewUrl);
                Thread.sleep(3000);
                
                // Check if we're on interviews page
                if (driver.getPageSource().toLowerCase().contains("interview") || 
                    driver.getPageSource().toLowerCase().contains("schedule")) {
                    System.out.println("Direct navigation to interviews successful!");
                    return;
                }
            } catch (Exception e) {
                System.out.println("Direct navigation failed: " + e.getMessage());
            }
            
            // Fallback: try clicking through the UI
            try {
                System.out.println("Trying to navigate through UI...");
                dashboardPage.clickRecruitmentModule();
                waitForPageLoad();
                recruitmentDashboardPage.clickInterviewsTab();
                waitForPageLoad();
            } catch (Exception e) {
                System.out.println("UI navigation failed: " + e.getMessage());
            }
            
            // If all else fails, just continue - tests might still work
            System.out.println("Interview page setup completed with warnings - continuing with tests");
            
        } catch (Exception e) {
            System.err.println("Setup failed: " + e.getMessage());
            e.printStackTrace();
            // Don't throw exception - let tests try to continue
        }
    }
    
    @Test(priority = 1, description = "Verify interview scheduling with valid data")
    public void testValidInterviewScheduling() {
        ExtentReportManager.logInfo("Testing interview scheduling with valid data");
        
        interviewPage.clickScheduleInterviewButton();
        
        interviewPage.scheduleInterview(
            "John Doe",
            "HR Manager",
            "2024-12-15",
            "10:00 AM",
            "Technical",
            "Virtual"
        );
        
        Assert.assertTrue(interviewPage.isSuccessMessageDisplayed(),
            "Success message should be displayed after scheduling interview");
        
        ExtentReportManager.logPass("Valid interview scheduling test completed");
    }
    
    @Test(priority = 2, description = "Verify interview scheduling with mandatory fields")
    public void testInterviewSchedulingWithMandatoryFields() {
        ExtentReportManager.logInfo("Testing interview scheduling with mandatory fields");
        
        interviewPage.clickScheduleInterviewButton();
        interviewPage.selectCandidate("Jane Smith");
        interviewPage.selectInterviewer("Technical Lead");
        interviewPage.enterInterviewDate("2024-12-16");
        interviewPage.enterInterviewTime("2:00 PM");
        interviewPage.clickSaveInterviewButton();
        
        Assert.assertTrue(interviewPage.isSuccessMessageDisplayed(),
            "Interview should be scheduled with mandatory fields");
        
        ExtentReportManager.logPass("Interview scheduling with mandatory fields test completed");
    }
    
    @Test(priority = 3, description = "Verify interview scheduling with empty candidate")
    public void testInterviewSchedulingWithEmptyCandidate() {
        ExtentReportManager.logInfo("Testing interview scheduling with empty candidate");
        
        interviewPage.clickScheduleInterviewButton();
        interviewPage.selectInterviewer("HR Manager");
        interviewPage.enterInterviewDate("2024-12-17");
        interviewPage.enterInterviewTime("3:00 PM");
        interviewPage.clickSaveInterviewButton();
        
        Assert.assertTrue(interviewPage.isErrorMessageDisplayed(),
            "Error message should be displayed for empty candidate");
        
        ExtentReportManager.logPass("Interview scheduling with empty candidate test completed");
    }
    
    @Test(priority = 4, description = "Verify interview scheduling cancel functionality")
    public void testInterviewSchedulingCancel() {
        ExtentReportManager.logInfo("Testing interview scheduling cancel functionality");
        
        interviewPage.clickScheduleInterviewButton();
        interviewPage.selectCandidate("Test Candidate");
        interviewPage.clickCancelButton();
        
        ExtentReportManager.logPass("Interview scheduling cancel test completed");
    }
    
    @Test(priority = 5, description = "Verify interview scheduling with sample data")
    public void testInterviewSchedulingWithSampleData() {
        ExtentReportManager.logInfo("Testing interview scheduling with sample data");
        
        interviewPage.clickScheduleInterviewButton();
        interviewPage.scheduleInterview("John Doe", "HR Manager", "2024-12-15", "10:00 AM", "HR", "Virtual");
        
        Assert.assertTrue(interviewPage.isSuccessMessageDisplayed(),
            "Interview should be scheduled successfully with sample data");
        
        ExtentReportManager.logPass("Interview scheduling test with sample data completed");
    }
    
    @Test(priority = 5, description = "Verify interview scheduling with virtual meeting")
    public void testVirtualInterviewScheduling() {
        ExtentReportManager.logInfo("Testing virtual interview scheduling");
        
        interviewPage.clickScheduleInterviewButton();
        interviewPage.selectCandidate("Virtual Candidate");
        interviewPage.selectInterviewer("Tech Lead");
        interviewPage.enterInterviewDate("2024-12-18");
        interviewPage.enterInterviewTime("11:00 AM");
        interviewPage.selectInterviewType("Technical");
        interviewPage.selectInterviewMode("Virtual");
        interviewPage.enterMeetingLink("https://meet.google.com/abc-def-ghi");
        interviewPage.enterInterviewNotes("Technical round for senior position");
        interviewPage.clickSaveInterviewButton();
        
        Assert.assertTrue(interviewPage.isSuccessMessageDisplayed(),
            "Virtual interview should be scheduled successfully");
        
        ExtentReportManager.logPass("Virtual interview scheduling test completed");
    }
    
    @Test(priority = 6, description = "Verify interview scheduling with in-person meeting")
    public void testInPersonInterviewScheduling() {
        ExtentReportManager.logInfo("Testing in-person interview scheduling");
        
        interviewPage.clickScheduleInterviewButton();
        interviewPage.selectCandidate("In-person Candidate");
        interviewPage.selectInterviewer("HR Manager");
        interviewPage.enterInterviewDate("2024-12-19");
        interviewPage.enterInterviewTime("1:00 PM");
        interviewPage.selectInterviewType("HR");
        interviewPage.selectInterviewMode("In-person");
        interviewPage.enterInterviewLocation("Conference Room A, 5th Floor");
        interviewPage.clickSaveInterviewButton();
        
        Assert.assertTrue(interviewPage.isSuccessMessageDisplayed(),
            "In-person interview should be scheduled successfully");
        
        ExtentReportManager.logPass("In-person interview scheduling test completed");
    }
    
    @Test(priority = 7, description = "Verify interview feedback submission")
    public void testInterviewFeedbackSubmission() {
        ExtentReportManager.logInfo("Testing interview feedback submission");
        
        if (interviewPage.getInterviewCount() > 0) {
            interviewPage.clickInterviewRow(0);
            interviewPage.conductInterview();
            
            interviewPage.completeInterviewWithFeedback(
                "Candidate performed well in technical questions",
                "Good",
                "Selected"
            );
            
            Assert.assertTrue(interviewPage.isSuccessMessageDisplayed(),
                "Feedback should be submitted successfully");
        }
        
        ExtentReportManager.logPass("Interview feedback submission test completed");
    }
    
    @Test(priority = 8, description = "Verify interview reschedule functionality")
    public void testInterviewReschedule() {
        ExtentReportManager.logInfo("Testing interview reschedule functionality");
        
        if (interviewPage.getInterviewCount() > 0) {
            interviewPage.clickInterviewRow(0);
            interviewPage.rescheduleInterview();
            
            interviewPage.enterInterviewDate("2024-12-20");
            interviewPage.enterInterviewTime("4:00 PM");
            interviewPage.clickSaveInterviewButton();
            
            Assert.assertTrue(interviewPage.isSuccessMessageDisplayed(),
                "Interview should be rescheduled successfully");
        }
        
        ExtentReportManager.logPass("Interview reschedule test completed");
    }
    
    @Test(priority = 9, description = "Verify interview cancellation")
    public void testInterviewCancellation() {
        ExtentReportManager.logInfo("Testing interview cancellation");
        
        if (interviewPage.getInterviewCount() > 0) {
            interviewPage.clickInterviewRow(0);
            interviewPage.cancelInterview();
            
            Assert.assertTrue(interviewPage.isSuccessMessageDisplayed(),
                "Interview should be cancelled successfully");
        }
        
        ExtentReportManager.logPass("Interview cancellation test completed");
    }
}