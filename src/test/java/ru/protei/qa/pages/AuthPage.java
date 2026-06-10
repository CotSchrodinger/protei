package ru.protei.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object формы авторизации (блок {@code #authPage}).
 *
 * <p>Локаторы спрятаны внутри класса — тесты работают с действиями
 * («ввести email», «войти»), а не с деталями вёрстки. Методы-действия
 * возвращают Page Object (Fluent API) для читаемых цепочек вызовов.
 */
public class AuthPage extends BasePage {

    private final By emailInput = By.id("loginEmail");
    private final By passwordInput = By.id("loginPassword");
    private final By submitButton = By.id("authButton");

    // Ошибки ищем внутри своего контейнера, чтобы не пересечься с формой данных.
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

    /**
     * Полный сценарий входа.
     *
     * @return Page Object формы добавления данных. Объект валиден (форма реально
     * открыта) только при успешном входе — проверяйте {@link DataFormPage#isOpen()}.
     */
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
