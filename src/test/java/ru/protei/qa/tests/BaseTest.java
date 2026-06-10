package ru.protei.qa.tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import ru.protei.qa.driver.DriverFactory;
import ru.protei.qa.pages.AuthPage;

import java.net.URL;
import java.util.Objects;

public abstract class BaseTest {

    protected static final String VALID_EMAIL = "test@protei.ru";
    protected static final String VALID_PASSWORD = "test";

    protected WebDriver driver;
    protected AuthPage authPage;

    @BeforeEach
    void openPage() {
        driver = DriverFactory.getDriver();
        driver.get(testPageUrl());
        authPage = new AuthPage(driver);
    }

    @AfterEach
    void closeBrowser() {
        DriverFactory.quitDriver();
    }

    private String testPageUrl() {
        URL resource = Objects.requireNonNull(
                getClass().getClassLoader().getResource("qa-test.html"),
                "qa-test.html не найден в test resources");
        return resource.toString();
    }
}
