package com.horilla.automation.pages;

import com.horilla.automation.base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class InterviewPage extends BasePage {
    
    @FindBy(id = "candidate")
    private WebElement candidateDropdown;
    
    @FindBy(id = "interviewer")
    private WebElement interviewerDropdown;
    
    @FindBy(id = "interview_date")
    private WebElement interviewDateField;
    
    @FindBy(id = "interview_time")
    private WebElement interviewTimeField;
    
    @FindBy(id = "interview_type")
    private WebElement interviewTypeDropdown;
    
    @FindBy(id = "interview_mode")
    private WebElement interviewModeDropdown;
    
    @FindBy(id = "meeting_link")
    private WebElement meetingLinkField;
    
    @FindBy(id = "interview_location")
    private WebElement interviewLocationField;
    
    @FindBy(id = "interview_notes")
    private WebElement interviewNotesField;
    
    @FindBy(xpath = "//button[contains(text(),'Schedule Interview')]")
    private WebElement scheduleInterviewButton;
    
    @FindBy(xpath = "//button[contains(text(),'Save Interview')]")
    private WebElement saveInterviewButton;
    
    @FindBy(xpath = "//button[contains(text(),'Cancel')]")
    private WebElement cancelButton;
    
    @FindBy(css = ".success-message")
    private WebElement successMessage;
    
    @FindBy(css = ".error-message")
    private WebElement errorMessage;
    
    @FindBy(css = ".interview-list-table")
    private WebElement interviewListTable;
    
    @FindBy(css = ".interview-row")
    private List<WebElement> interviewRows;
    
    @FindBy(xpath = "//button[contains(text(),'Conduct Interview')]")
    private WebElement conductInterviewButton;
    
    @FindBy(xpath = "//button[contains(text(),'Reschedule')]")
    private WebElement rescheduleButton;
    
    @FindBy(xpath = "//button[contains(text(),'Cancel Interview')]")
    private WebElement cancelInterviewButton;
    
    @FindBy(id = "interview_feedback")
    private WebElement interviewFeedbackField;
    
    @FindBy(id = "interview_rating")
    private WebElement interviewRatingDropdown;
    
    @FindBy(id = "interview_result")
    private WebElement interviewResultDropdown;
    
    @FindBy(xpath = "//button[contains(text(),'Submit Feedback')]")
    private WebElement submitFeedbackButton;
    
    public InterviewPage(WebDriver driver) {
        super(driver);
    }
    
    public void selectCandidate(String candidateName) {
        selectByVisibleText(candidateDropdown, candidateName);
    }
    
    public void selectInterviewer(String interviewerName) {
        selectByVisibleText(interviewerDropdown, interviewerName);
    }
    
    public void enterInterviewDate(String date) {
        type(interviewDateField, date);
    }
    
    public void enterInterviewTime(String time) {
        type(interviewTimeField, time);
    }
    
    public void selectInterviewType(String interviewType) {
        selectByVisibleText(interviewTypeDropdown, interviewType);
    }
    
    public void selectInterviewMode(String interviewMode) {
        selectByVisibleText(interviewModeDropdown, interviewMode);
    }
    
    public void enterMeetingLink(String meetingLink) {
        type(meetingLinkField, meetingLink);
    }
    
    public void enterInterviewLocation(String location) {
        type(interviewLocationField, location);
    }
    
    public void enterInterviewNotes(String notes) {
        type(interviewNotesField, notes);
    }
    
    public void clickScheduleInterviewButton() {
        click(scheduleInterviewButton);
    }
    
    public void clickSaveInterviewButton() {
        click(saveInterviewButton);
    }
    
    public void clickCancelButton() {
        click(cancelButton);
    }
    
    public boolean isSuccessMessageDisplayed() {
        return isElementDisplayed(successMessage);
    }
    
    public String getSuccessMessage() {
        return getText(successMessage);
    }
    
    public boolean isErrorMessageDisplayed() {
        return isElementDisplayed(errorMessage);
    }
    
    public String getErrorMessage() {
        return getText(errorMessage);
    }
    
    public int getInterviewCount() {
        return interviewRows.size();
    }
    
    public void clickInterviewRow(int index) {
        if (index < interviewRows.size()) {
            click(interviewRows.get(index));
        }
    }
    
    public void conductInterview() {
        click(conductInterviewButton);
    }
    
    public void rescheduleInterview() {
        click(rescheduleButton);
    }
    
    public void cancelInterview() {
        click(cancelInterviewButton);
    }
    
    public void enterInterviewFeedback(String feedback) {
        type(interviewFeedbackField, feedback);
    }
    
    public void selectInterviewRating(String rating) {
        selectByVisibleText(interviewRatingDropdown, rating);
    }
    
    public void selectInterviewResult(String result) {
        selectByVisibleText(interviewResultDropdown, result);
    }
    
    public void submitFeedback() {
        click(submitFeedbackButton);
    }
    
    public void scheduleInterview(String candidate, String interviewer, String date, 
                                String time, String type, String mode) {
        selectCandidate(candidate);
        selectInterviewer(interviewer);
        enterInterviewDate(date);
        enterInterviewTime(time);
        selectInterviewType(type);
        selectInterviewMode(mode);
        clickSaveInterviewButton();
        waitForPageToLoad();
    }
    
    public void completeInterviewWithFeedback(String feedback, String rating, String result) {
        enterInterviewFeedback(feedback);
        selectInterviewRating(rating);
        selectInterviewResult(result);
        submitFeedback();
        waitForPageToLoad();
    }
}