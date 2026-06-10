package ru.protei.qa.tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import ru.protei.qa.pages.DataFormPage;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Форма авторизации")
class AuthTests extends BaseTest {

    @Test
    @DisplayName("Верные логин и пароль открывают форму добавления данных")
    void successfulLoginOpensDataForm() {
        DataFormPage dataForm = authPage.loginAs(VALID_EMAIL, VALID_PASSWORD);

        assertTrue(dataForm.isOpen(),
                "После успешного входа должна открыться форма добавления данных");
    }

    @Test
    @DisplayName("Неверный формат E-Mail показывает ошибку формата")
    void invalidEmailFormatShowsError() {
        authPage.typeEmail("notanemail").typePassword(VALID_PASSWORD).submit();

        assertTrue(authPage.isEmailFormatErrorShown());
        assertEquals("Неверный формат E-Mail", authPage.emailFormatErrorText());
    }

    @Test
    @DisplayName("Корректный формат, но неизвестный пользователь — ошибка учётных данных")
    void unknownUserShowsCredentialsError() {
        authPage.loginAs("someone@protei.ru", VALID_PASSWORD);

        assertTrue(authPage.isInvalidCredentialsErrorShown());
        assertEquals("Неверный E-Mail или пароль", authPage.invalidCredentialsErrorText());
    }

    @Test
    @DisplayName("Верный E-Mail, но неверный пароль — ошибка учётных данных")
    void wrongPasswordShowsCredentialsError() {
        authPage.loginAs(VALID_EMAIL, "wrongpassword");

        assertTrue(authPage.isInvalidCredentialsErrorShown());
    }

    @Test
    @DisplayName("Пустые поля — ошибка формата E-Mail (пустая строка не проходит валидацию)")
    void emptyFieldsShowFormatError() {
        authPage.submit();

        assertTrue(authPage.isEmailFormatErrorShown());
    }

    @ParameterizedTest(name = "[{index}] \"{0}\" — неверный формат")
    @ValueSource(strings = {"plainaddress", "@protei.ru", "test@", "-test@protei.ru"})
    @DisplayName("Различные некорректные E-Mail дают ошибку формата")
    void variousInvalidEmailsRejected(String email) {
        authPage.typeEmail(email).typePassword(VALID_PASSWORD).submit();

        assertTrue(authPage.isEmailFormatErrorShown(),
                "Ожидалась ошибка формата для адреса: " + email);
    }
}
