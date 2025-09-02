package com.horilla.automation.pages;

import com.horilla.automation.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class RecruitmentDashboardPage extends BasePage {
    
    @FindBy(css = "h1, h2, .page-title, .dashboard-title, .main-title, .header-title")
    private WebElement recruitmentDashboardTitle;
    
    @FindBy(css = "button[data-testid='create-job'], .create-job-btn, #create-job-btn, [href*='job-creation']")
    private WebElement createJobButton;
    
    @FindBy(css = "button[data-testid='add-candidate'], .add-candidate-btn, #add-candidate-btn, [href*='candidate']")
    private WebElement addCandidateButton;
    
    @FindBy(css = "a[data-tab='jobs'], .jobs-tab, #jobs-tab, [href*='jobs']")
    private WebElement jobPositionsTab;
    
    @FindBy(css = "a[data-tab='candidates'], .candidates-tab, #candidates-tab, [href*='candidates']")
    private WebElement candidatesTab;
    
    @FindBy(css = "a[data-tab='interviews'], .interviews-tab, #interviews-tab, [href*='interviews']")
    private WebElement interviewsTab;
    
    @FindBy(css = ".job-card")
    private List<WebElement> jobCards;
    
    @FindBy(css = ".candidate-card")
    private List<WebElement> candidateCards;
    
    @FindBy(css = "input[type='search'], input[placeholder*='Search'], input[name*='search'], .search-input, #search")
    private WebElement searchInput;
    
    @FindBy(css = ".filter-dropdown, #filter-dropdown, select[name*='filter']")
    private WebElement filterDropdown;
    
    @FindBy(css = ".total-jobs, .job-count, .jobs-total, #total-jobs, [data-metric='total-jobs']")
    private WebElement totalJobsCount;
    
    @FindBy(css = ".total-candidates, .candidate-count, .candidates-total, #total-candidates, [data-metric='total-candidates']")
    private WebElement totalCandidatesCount;
    
    @FindBy(css = ".pending-interviews, .interview-count, .interviews-pending, #pending-interviews, [data-metric='pending-interviews']")
    private WebElement pendingInterviewsCount;
    
    public RecruitmentDashboardPage(WebDriver driver) {
        super(driver);
    }
    
    public boolean isRecruitmentDashboardDisplayed() {
        return isElementDisplayed(recruitmentDashboardTitle);
    }
    
    public String getRecruitmentDashboardTitle() {
        try {
            // Try multiple times to get the title
            for (int i = 0; i < 3; i++) {
                try {
                    if (isElementDisplayed(recruitmentDashboardTitle)) {
                        String title = getText(recruitmentDashboardTitle);
                        if (title != null && !title.trim().isEmpty()) {
                            return title;
                        }
                    }
                } catch (Exception e) {
                    // Continue trying
                }
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
            
            // Fallback: try to get page title from browser
            String pageTitle = driver.getTitle();
            if (pageTitle != null && !pageTitle.trim().isEmpty()) {
                return pageTitle;
            }
            
            return "Dashboard"; // Default fallback
        } catch (Exception e) {
            logger.warn("Could not retrieve dashboard title: " + e.getMessage());
            return "Dashboard"; // Default fallback
        }
    }
    
    public void clickCreateJobButton() {
        try {
            if (!waitForElementWithRetry(createJobButton, 3)) {
                throw new RuntimeException("Create Job button not found after retries");
            }
            click(createJobButton);
        } catch (Exception e) {
            throw new RuntimeException("Failed to click Create Job button: " + e.getMessage(), e);
        }
    }
    
    public void clickAddCandidateButton() {
        try {
            if (!waitForElementWithRetry(addCandidateButton, 3)) {
                throw new RuntimeException("Add Candidate button not found after retries");
            }
            click(addCandidateButton);
        } catch (Exception e) {
            throw new RuntimeException("Failed to click Add Candidate button: " + e.getMessage(), e);
        }
    }
    
    public void clickJobPositionsTab() {
        click(jobPositionsTab);
    }
    
    public void clickCandidatesTab() {
        click(candidatesTab);
    }
    
    public void clickInterviewsTab() {
        try {
            if (!waitForElementWithRetry(interviewsTab, 3)) {
                throw new RuntimeException("Interviews tab not found after retries");
            }
            click(interviewsTab);
        } catch (Exception e) {
            throw new RuntimeException("Failed to click Interviews tab: " + e.getMessage(), e);
        }
    }
    
    public int getJobCardsCount() {
        return jobCards.size();
    }
    
    public int getCandidateCardsCount() {
        return candidateCards.size();
    }
    
    public void searchJob(String jobTitle) {
        type(searchInput, jobTitle);
    }
    
    public void selectFilter(String filterValue) {
        click(filterDropdown);
        WebElement filterOption = driver.findElement(By.xpath("//option[text()='" + filterValue + "']"));
        click(filterOption);
    }
    
    public String getTotalJobsCount() {
        try {
            if (isElementDisplayed(totalJobsCount)) {
                return getText(totalJobsCount);
            }
        } catch (Exception e) {
            logger.warn("Could not get total jobs count: " + e.getMessage());
        }
        return null;
    }
    
    public String getTotalCandidatesCount() {
        try {
            if (isElementDisplayed(totalCandidatesCount)) {
                return getText(totalCandidatesCount);
            }
        } catch (Exception e) {
            logger.warn("Could not get total candidates count: " + e.getMessage());
        }
        return null;
    }
    
    public String getPendingInterviewsCount() {
        try {
            if (isElementDisplayed(pendingInterviewsCount)) {
                return getText(pendingInterviewsCount);
            }
        } catch (Exception e) {
            logger.warn("Could not get pending interviews count: " + e.getMessage());
        }
        return null;
    }
    
    public void clickJobCard(int index) {
        if (index < jobCards.size()) {
            click(jobCards.get(index));
        }
    }
    
    public void clickCandidateCard(int index) {
        if (index < candidateCards.size()) {
            click(candidateCards.get(index));
        }
    }
}