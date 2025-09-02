package com.horilla.automation.pages;

import com.horilla.automation.base.BasePage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {
    
    private static final Logger logger = LogManager.getLogger(LoginPage.class);
    
    @FindBy(name = "username")
    private WebElement usernameField;
    
    @FindBy(name = "password")
    private WebElement passwordField;
    
    @FindBy(css = "button[type='submit'], .login-btn, #login-btn, input[type='submit']")
    private WebElement loginButton;
    
    @FindBy(css = ".oh-alert--warning, .alert, .error-message, .swal2-container, [data-alert='error']")
    private WebElement errorMessage;
    
    @FindBy(css = "a[href*='forgot'], .forgot-password, #forgot-password")
    private WebElement forgotPasswordLink;
    
    // Additional selectors for different error message types
    @FindBy(css = ".swal2-html-container")
    private WebElement sweetAlertMessage;
    
    @FindBy(css = ".swal2-title")
    private WebElement sweetAlertTitle;
    
    public LoginPage(WebDriver driver) {
        super(driver);
    }
    
    public void enterUsername(String username) {
        type(usernameField, username);
    }
    
    public void enterPassword(String password) {
        type(passwordField, password);
    }
    
    public void clickLoginButton() {
        click(loginButton);
    }
    
    public boolean isErrorMessageDisplayed() {
        try {
            // Check for SweetAlert error popup
            if (isElementDisplayed(sweetAlertTitle) || isElementDisplayed(sweetAlertMessage)) {
                logger.info("SweetAlert error message detected");
                return true;
            }
            
            // Check for regular DOM error message
            if (isElementDisplayed(errorMessage)) {
                logger.info("DOM error message detected");
                return true;
            }
            
            return false;
        } catch (Exception e) {
            logger.warn("Error checking for error message: " + e.getMessage());
            return false;
        }
    }
    
    public String getErrorMessage() {
        try {
            if (isElementDisplayed(sweetAlertTitle)) {
                return getText(sweetAlertTitle);
            }
            if (isElementDisplayed(sweetAlertMessage)) {
                return getText(sweetAlertMessage);
            }
            if (isElementDisplayed(errorMessage)) {
                return getText(errorMessage);
            }
        } catch (Exception e) {
            logger.warn("Error getting error message text: " + e.getMessage());
        }
        return "Error message not found";
    }
    
    public void clickForgotPasswordLink() {
        click(forgotPasswordLink);
    }
    
    public void login(String username, String password) {
        try {
            logger.info("Attempting login with username: " + username);
            enterUsername(username);
            enterPassword(password);
            clickLoginButton();
            waitForPageToLoad();
            
            logger.info("Login process completed");
        } catch (Exception e) {
            logger.error("Error during login process: " + e.getMessage());
            throw new RuntimeException("Login failed: " + e.getMessage(), e);
        }
    }
    
    public boolean waitForErrorMessage(int timeoutInSeconds) {
        long startTime = System.currentTimeMillis();
        long timeoutMillis = timeoutInSeconds * 1000L;
        
        while (System.currentTimeMillis() - startTime < timeoutMillis) {
            if (isErrorMessageDisplayed()) {
                logger.info("Error message detected");
                return true;
            }
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return false;
            }
        }
        logger.info("No error message detected after " + timeoutInSeconds + " seconds");
        return false;
    }
    
    public boolean isLoginSuccessful() {
        try {
            waitForPageToLoad();
            
            // If login fields are no longer visible, login might be successful
            boolean loginFieldsVisible = isElementDisplayed(usernameField) && isElementDisplayed(passwordField);
            
            if (!loginFieldsVisible) {
                logger.info("Login fields no longer visible - login appears successful");
                return true;
            } else {
                logger.info("Login fields still visible - login likely failed");
                return false;
            }
        } catch (Exception e) {
            logger.warn("Error checking login success: " + e.getMessage());
            return false;
        }
    }
}