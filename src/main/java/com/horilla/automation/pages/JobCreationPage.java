package com.horilla.automation.pages;

import com.horilla.automation.base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class JobCreationPage extends BasePage {
    
    @FindBy(id = "job_title")
    private WebElement jobTitleField;
    
    @FindBy(id = "job_position")
    private WebElement jobPositionDropdown;
    
    @FindBy(id = "department")
    private WebElement departmentDropdown;
    
    @FindBy(id = "job_description")
    private WebElement jobDescriptionField;
    
    @FindBy(id = "requirements")
    private WebElement requirementsField;
    
    @FindBy(id = "experience_required")
    private WebElement experienceRequiredField;
    
    @FindBy(id = "salary_range")
    private WebElement salaryRangeField;
    
    @FindBy(id = "location")
    private WebElement locationField;
    
    @FindBy(id = "employment_type")
    private WebElement employmentTypeDropdown;
    
    @FindBy(id = "application_deadline")
    private WebElement applicationDeadlineField;
    
    @FindBy(id = "recruiter")
    private WebElement recruiterDropdown;
    
    @FindBy(css = "button[type='submit'], button[data-testid='save-job'], .save-job-btn, #save-job")
    private WebElement saveJobButton;
    
    @FindBy(css = "button[type='button']:contains('Cancel'), button[data-testid='cancel'], .cancel-btn, #cancel")
    private WebElement cancelButton;
    
    @FindBy(css = ".success-message, .alert-success, .notification-success, [data-alert='success']")
    private WebElement successMessage;
    
    @FindBy(css = ".error-message, .alert-error, .notification-error, [data-alert='error']")
    private WebElement errorMessage;
    
    @FindBy(id = "is_published")
    private WebElement publishJobCheckbox;
    
    public JobCreationPage(WebDriver driver) {
        super(driver);
    }
    
    public void enterJobTitle(String jobTitle) {
        type(jobTitleField, jobTitle);
    }
    
    public void selectJobPosition(String jobPosition) {
        selectByVisibleText(jobPositionDropdown, jobPosition);
    }
    
    public void selectDepartment(String department) {
        selectByVisibleText(departmentDropdown, department);
    }
    
    public void enterJobDescription(String jobDescription) {
        type(jobDescriptionField, jobDescription);
    }
    
    public void enterRequirements(String requirements) {
        type(requirementsField, requirements);
    }
    
    public void enterExperienceRequired(String experience) {
        type(experienceRequiredField, experience);
    }
    
    public void enterSalaryRange(String salaryRange) {
        type(salaryRangeField, salaryRange);
    }
    
    public void enterLocation(String location) {
        type(locationField, location);
    }
    
    public void selectEmploymentType(String employmentType) {
        selectByVisibleText(employmentTypeDropdown, employmentType);
    }
    
    public void enterApplicationDeadline(String deadline) {
        type(applicationDeadlineField, deadline);
    }
    
    public void selectRecruiter(String recruiter) {
        selectByVisibleText(recruiterDropdown, recruiter);
    }
    
    public void clickPublishJobCheckbox() {
        click(publishJobCheckbox);
    }
    
    public void clickSaveJobButton() {
        click(saveJobButton);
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
    
    public void createJob(String jobTitle, String department, String jobDescription, 
                         String requirements, String experience, String location) {
        enterJobTitle(jobTitle);
        selectDepartment(department);
        enterJobDescription(jobDescription);
        enterRequirements(requirements);
        enterExperienceRequired(experience);
        enterLocation(location);
        clickSaveJobButton();
        waitForPageToLoad();
    }
}