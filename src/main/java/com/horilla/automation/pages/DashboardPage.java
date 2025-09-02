package com.horilla.automation.pages;

import com.horilla.automation.base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class DashboardPage extends BasePage {
    
    @FindBy(xpath = "//span[contains(text(),'Recruitment')] | //a[contains(@href,'recruitment')] | //*[contains(text(),'Recruitment')] | //*[@id='recruitment-module'] | //li[contains(text(),'Recruitment')] | //button[contains(text(),'Recruitment')] | //*[contains(@class,'recruitment')] | //nav//a[contains(text(),'Recruitment')] | //div[contains(@class,'sidebar')]//span[contains(text(),'Recruitment')]")
    private WebElement recruitmentModule;
    
    @FindBy(css = ".user-profile, .profile-dropdown, [data-toggle='dropdown']")
    private WebElement userProfile;
    
    @FindBy(xpath = "//a[contains(text(),'Logout')] | //a[contains(@href,'logout')] | //*[contains(text(),'Sign out')]")
    private WebElement logoutLink;
    
    @FindBy(css = ".dashboard-title, h1, .main-title, .page-title")
    private WebElement dashboardTitle;
    
    @FindBy(xpath = "//div[contains(@class,'notification')] | //i[contains(@class,'bell')] | //*[contains(@class,'notification-bell')]")
    private WebElement notificationBell;
    
    public DashboardPage(WebDriver driver) {
        super(driver);
    }
    
    public void clickRecruitmentModule() {
        try {
            waitForPageToLoad();
            Thread.sleep(2000); // Allow page elements to settle
            
            if (!waitForElementWithRetry(recruitmentModule, 3)) {
                throw new RuntimeException("Recruitment module element not found after retries");
            }
            
            scrollToElement(recruitmentModule);
            Thread.sleep(1000); // Allow scroll to complete
            
            click(recruitmentModule);
            waitForPageToLoad();
            Thread.sleep(2000); // Allow navigation to complete
            
        } catch (Exception e) {
            logger.error("Failed to click Recruitment module: " + e.getMessage());
            throw new RuntimeException("Failed to navigate to Recruitment module", e);
        }
    }
    
    public void clickUserProfile() {
        click(userProfile);
    }
    
    public void logout() {
        clickUserProfile();
        click(logoutLink);
    }
    
    public boolean isDashboardDisplayed() {
        return isElementDisplayed(dashboardTitle);
    }
    
    public String getDashboardTitle() {
        return getText(dashboardTitle);
    }
    
    public void clickNotificationBell() {
        click(notificationBell);
    }
}