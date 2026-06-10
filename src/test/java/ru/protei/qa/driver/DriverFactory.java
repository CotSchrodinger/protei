package ru.protei.qa.driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

/**
 * Фабрика WebDriver.
 *
 * <p>Драйвер хранится в {@link ThreadLocal}, чтобы тесты можно было безопасно
 * гонять параллельно — каждый поток получает свой экземпляр браузера.
 *
 * <p>Паттерн «Singleton per thread»: точка создания и уничтожения драйвера
 * вынесена из тестов, поэтому конфигурация браузера задаётся в одном месте.
 */
public final class DriverFactory {

    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    private DriverFactory() {
    }

    /** Возвращает драйвер текущего потока, создавая его при первом обращении. */
    public static WebDriver getDriver() {
        if (DRIVER.get() == null) {
            DRIVER.set(createChromeDriver());
        }
        return DRIVER.get();
    }

    /** Закрывает браузер и очищает ThreadLocal. */
    public static void quitDriver() {
        WebDriver driver = DRIVER.get();
        if (driver != null) {
            driver.quit();
            DRIVER.remove();
        }
    }

    private static WebDriver createChromeDriver() {
        ChromeOptions options = new ChromeOptions();
        if (Boolean.parseBoolean(System.getProperty("headless", "true"))) {
            options.addArguments("--headless=new");
        }
        options.addArguments("--window-size=1280,1024");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-gpu");
        options.addArguments("--disable-dev-shm-usage");
        // Selenium 4.6+ сам находит/скачивает chromedriver через Selenium Manager.
        return new ChromeDriver(options);
    }
}
