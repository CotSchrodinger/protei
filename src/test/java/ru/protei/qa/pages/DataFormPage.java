package ru.protei.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

/**
 * Page Object формы добавления данных (блок {@code #inputsPage}).
 *
 * <p>Показывается после успешной авторизации. Помимо ввода и отправки умеет
 * читать строки итоговой таблицы — это позволяет проверять не только факт
 * добавления, но и корректность отображённых значений.
 */
public class DataFormPage extends BasePage {

    /** Значения выпадающего списка «Пол» (в форме нет value — используется видимый текст). */
    public enum Gender {
        MALE("Мужской"),
        FEMALE("Женский");

        private final String label;

        Gender(String label) {
            this.label = label;
        }

        public String label() {
            return label;
        }
    }

    private final By emailInput = By.id("dataEmail");
    private final By nameInput = By.id("dataName");
    private final By genderSelect = By.id("dataGender");
    private final By check11 = By.id("dataCheck11");
    private final By check12 = By.id("dataCheck12");
    private final By submitButton = By.id("dataSend");

    private final By emailFormatError = By.cssSelector("#dataAlertsHolder #emailFormatError");
    private final By blankNameError = By.cssSelector("#dataAlertsHolder #blankNameError");

    private final By tableRows = By.cssSelector("#dataTable tbody tr");
    private final By openModal = By.cssSelector(".uk-modal.uk-open");

    public DataFormPage(WebDriver driver) {
        super(driver);
    }

    /** {@code true}, если форма добавления открыта (виден её первый инпут). */
    public boolean isOpen() {
        return isVisible(emailInput);
    }

    public DataFormPage typeEmail(String email) {
        type(emailInput, email);
        return this;
    }

    public DataFormPage typeName(String name) {
        type(nameInput, name);
        return this;
    }

    public DataFormPage selectGender(Gender gender) {
        new Select(waitVisible(genderSelect)).selectByVisibleText(gender.label());
        return this;
    }

    public DataFormPage setOption11(boolean checked) {
        setCheckbox(check11, checked);
        return this;
    }

    public DataFormPage setOption12(boolean checked) {
        setCheckbox(check12, checked);
        return this;
    }

    /**
     * Выбирает радиокнопку из группы «Выбор 2».
     *
     * @param option 1, 2 или 3 — соответствует вариантам 2.1 / 2.2 / 2.3
     */
    public DataFormPage selectRadio(int option) {
        By locator = switch (option) {
            case 1 -> By.id("dataSelect21");
            case 2 -> By.id("dataSelect22");
            case 3 -> By.id("dataSelect23");
            default -> throw new IllegalArgumentException("Радио 1..3, передано: " + option);
        };
        waitClickable(locator).click();
        return this;
    }

    public DataFormPage submit() {
        click(submitButton);
        return this;
    }

    public int rowCount() {
        return driver.findElements(tableRows).size();
    }

    /** Дожидается, пока в таблице окажется ровно {@code expected} строк. */
    public DataFormPage waitForRowCount(int expected) {
        wait.until(ExpectedConditions.numberOfElementsToBe(tableRows, expected));
        return this;
    }

    /** Ячейки последней строки таблицы: E-Mail, Имя, Пол, Выбор 1, Выбор 2. */
    public List<String> lastRow() {
        List<WebElement> rows = driver.findElements(tableRows);
        if (rows.isEmpty()) {
            return List.of();
        }
        WebElement last = rows.get(rows.size() - 1);
        return last.findElements(By.tagName("td")).stream()
                .map(WebElement::getText)
                .toList();
    }

    public boolean isEmailFormatErrorShown() {
        return isVisible(emailFormatError);
    }

    public boolean isBlankNameErrorShown() {
        return isVisible(blankNameError);
    }

    public String emailFormatErrorText() {
        return textOf(emailFormatError);
    }

    public String blankNameErrorText() {
        return textOf(blankNameError);
    }

    /** Текст модального окна об успехе (UIkit modal). */
    public String successModalText() {
        return waitVisible(openModal).getText();
    }

    private void setCheckbox(By locator, boolean checked) {
        WebElement box = waitVisible(locator);
        if (box.isSelected() != checked) {
            box.click();
        }
    }
}
