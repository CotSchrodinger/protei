package ru.protei.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class AuthPage extends BasePage {

    private final By emailInput = By.id("loginEmail");
    private final By passwordInput = By.id("loginPassword");
    private final By submitButton = By.id("authButton");

    private final By emailFormatError = By.cssSelector("#authAlertsHolder #emailFormatError");
    private final By invalidCredentialsError = By.cssSelector("#authAlertsHolder #invalidEmailPassword");

    public AuthPage(WebDriver driver) {
        super(driver);
    }

    public AuthPage typeEmail(String email) {
        type(emailInput, email);
        return this;
    }

    public AuthPage typePassword(String password) {
        type(passwordInput, password);
        return this;
    }

    public AuthPage submit() {
        click(submitButton);
        return this;
    }

    public DataFormPage loginAs(String email, String password) {
        typeEmail(email);
        typePassword(password);
        submit();
        return new DataFormPage(driver);
    }

    public boolean isEmailFormatErrorShown() {
        return isVisible(emailFormatError);
    }

    public boolean isInvalidCredentialsErrorShown() {
        return isVisible(invalidCredentialsError);
    }

    public String emailFormatErrorText() {
        return textOf(emailFormatError);
    }

    public String invalidCredentialsErrorText() {
        return textOf(invalidCredentialsError);
    }
}
