package ru.protei.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Базовый Page Object.
 *
 * <p>Инкапсулирует {@link WebDriver} и общие действия: ввод, клик, проверку
 * видимости, чтение текста. Все ожидания — явные ({@link WebDriverWait}),
 * неявные (implicit wait) намеренно не используются, чтобы не смешивать
 * две модели ожидания.
 */
public abstract class BasePage {

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    protected WebElement waitVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement waitClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected void type(By locator, String text) {
        WebElement field = waitVisible(locator);
        field.clear();
        field.sendKeys(text);
    }

    protected void click(By locator) {
        waitClickable(locator).click();
    }

    /** {@code true}, если элемент появился и виден в пределах таймаута, иначе {@code false}. */
    protected boolean isVisible(By locator) {
        try {
            return waitVisible(locator).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    protected String textOf(By locator) {
        return waitVisible(locator).getText();
    }
}
