package com.horilla.automation.pages;

import com.horilla.automation.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class CandidatePage extends BasePage {
    
    @FindBy(id = "first_name")
    private WebElement firstNameField;
    
    @FindBy(id = "last_name")
    private WebElement lastNameField;
    
    @FindBy(id = "email")
    private WebElement emailField;
    
    @FindBy(id = "phone")
    private WebElement phoneField;
    
    @FindBy(id = "job_position")
    private WebElement jobPositionDropdown;
    
    @FindBy(id = "resume_upload")
    private WebElement resumeUploadField;
    
    @FindBy(id = "cover_letter")
    private WebElement coverLetterField;
    
    @FindBy(id = "linkedin_profile")
    private WebElement linkedinProfileField;
    
    @FindBy(id = "experience")
    private WebElement experienceField;
    
    @FindBy(id = "skills")
    private WebElement skillsField;
    
    @FindBy(id = "current_salary")
    private WebElement currentSalaryField;
    
    @FindBy(id = "expected_salary")
    private WebElement expectedSalaryField;
    
    @FindBy(id = "availability")
    private WebElement availabilityField;
    
    @FindBy(xpath = "//button[contains(text(),'Add Candidate')]")
    private WebElement addCandidateButton;
    
    @FindBy(xpath = "//button[contains(text(),'Save Candidate')]")
    private WebElement saveCandidateButton;
    
    @FindBy(xpath = "//button[contains(text(),'Cancel')]")
    private WebElement cancelButton;
    
    @FindBy(css = ".success-message")
    private WebElement successMessage;
    
    @FindBy(css = ".error-message")
    private WebElement errorMessage;
    
    @FindBy(css = ".candidate-list-table")
    private WebElement candidateListTable;
    
    @FindBy(css = ".search-candidate")
    private WebElement searchCandidateField;
    
    @FindBy(css = ".filter-by-job")
    private WebElement filterByJobDropdown;
    
    @FindBy(css = ".candidate-row")
    private List<WebElement> candidateRows;
    
    @FindBy(xpath = "//button[contains(text(),'Schedule Interview')]")
    private WebElement scheduleInterviewButton;
    
    public CandidatePage(WebDriver driver) {
        super(driver);
    }
    
    public void enterFirstName(String firstName) {
        type(firstNameField, firstName);
    }
    
    public void enterLastName(String lastName) {
        type(lastNameField, lastName);
    }
    
    public void enterEmail(String email) {
        type(emailField, email);
    }
    
    public void enterPhone(String phone) {
        type(phoneField, phone);
    }
    
    public void selectJobPosition(String jobPosition) {
        selectByVisibleText(jobPositionDropdown, jobPosition);
    }
    
    public void uploadResume(String resumePath) {
        resumeUploadField.sendKeys(resumePath);
    }
    
    public void enterCoverLetter(String coverLetter) {
        type(coverLetterField, coverLetter);
    }
    
    public void enterLinkedinProfile(String linkedinProfile) {
        type(linkedinProfileField, linkedinProfile);
    }
    
    public void enterExperience(String experience) {
        type(experienceField, experience);
    }
    
    public void enterSkills(String skills) {
        type(skillsField, skills);
    }
    
    public void enterCurrentSalary(String currentSalary) {
        type(currentSalaryField, currentSalary);
    }
    
    public void enterExpectedSalary(String expectedSalary) {
        type(expectedSalaryField, expectedSalary);
    }
    
    public void enterAvailability(String availability) {
        type(availabilityField, availability);
    }
    
    public void clickAddCandidateButton() {
        click(addCandidateButton);
    }
    
    public void clickSaveCandidateButton() {
        click(saveCandidateButton);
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
    
    public void searchCandidate(String candidateName) {
        type(searchCandidateField, candidateName);
    }
    
    public void filterByJob(String jobTitle) {
        selectByVisibleText(filterByJobDropdown, jobTitle);
    }
    
    public int getCandidateCount() {
        return candidateRows.size();
    }
    
    public void clickCandidateRow(int index) {
        if (index < candidateRows.size()) {
            click(candidateRows.get(index));
        }
    }
    
    public void scheduleInterview() {
        click(scheduleInterviewButton);
    }
    
    public void addCandidate(String firstName, String lastName, String email, 
                           String phone, String jobPosition) {
        enterFirstName(firstName);
        enterLastName(lastName);
        enterEmail(email);
        enterPhone(phone);
        selectJobPosition(jobPosition);
        clickSaveCandidateButton();
        waitForPageToLoad();
    }
    
    public boolean isCandidateInList(String candidateName) {
        searchCandidate(candidateName);
        return candidateRows.size() > 0;
    }
}