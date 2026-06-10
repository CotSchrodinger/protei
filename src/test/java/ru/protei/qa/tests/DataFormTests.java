package ru.protei.qa.tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.protei.qa.pages.DataFormPage;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Форма добавления данных")
class DataFormTests extends BaseTest {

    private DataFormPage dataForm;

    @BeforeEach
    void login() {
        // Базовый @BeforeEach (openPage) уже отработал — браузер на странице авторизации.
        dataForm = authPage.loginAs(VALID_EMAIL, VALID_PASSWORD);
        assertTrue(dataForm.isOpen(), "Предусловие: форма добавления должна быть открыта");
    }

    @Test
    @DisplayName("Полностью заполненная запись добавляется в таблицу с верными значениями")
    void addsFullRecord() {
        dataForm.typeEmail("user@protei.ru")
                .typeName("Иван")
                .selectGender(DataFormPage.Gender.MALE)
                .setOption11(true)
                .setOption12(true)
                .selectRadio(2)
                .submit()
                .waitForRowCount(1);

        assertEquals(
                List.of("user@protei.ru", "Иван", "Мужской", "1.1, 1.2", "2.2"),
                dataForm.lastRow());
    }

    @Test
    @DisplayName("Без отмеченных чекбоксов в колонке «Выбор 1» отображается «Нет»")
    void recordWithoutChecksShowsNet() {
        dataForm.typeEmail("anna@protei.ru")
                .typeName("Анна")
                .selectGender(DataFormPage.Gender.FEMALE)
                .submit()
                .waitForRowCount(1);

        List<String> row = dataForm.lastRow();
        assertEquals("Женский", row.get(2));
        assertEquals("Нет", row.get(3));
        assertEquals("", row.get(4), "Ни одна радиокнопка не выбрана — колонка пустая");
    }

    @Test
    @DisplayName("После добавления показывается модальное окно «Данные добавлены»")
    void showsSuccessModal() {
        dataForm.typeEmail("user@protei.ru").typeName("Пётр").selectRadio(1).submit();

        assertTrue(dataForm.successModalText().contains("Данные добавлены"),
                "Ожидалось модальное окно с подтверждением добавления");
    }

    @Test
    @DisplayName("Неверный формат E-Mail — ошибка и запись не добавляется")
    void invalidEmailShowsErrorAndAddsNoRow() {
        dataForm.typeEmail("bademail").typeName("Иван").submit();

        assertTrue(dataForm.isEmailFormatErrorShown());
        assertEquals("Неверный формат E-Mail", dataForm.emailFormatErrorText());
        assertEquals(0, dataForm.rowCount(), "При ошибке валидации строка добавляться не должна");
    }

    @Test
    @DisplayName("Пустое имя — ошибка обязательного поля и запись не добавляется")
    void emptyNameShowsErrorAndAddsNoRow() {
        dataForm.typeEmail("user@protei.ru").submit();

        assertTrue(dataForm.isBlankNameErrorShown());
        assertEquals("Поле имя не может быть пустым", dataForm.blankNameErrorText());
        assertEquals(0, dataForm.rowCount());
    }
}
