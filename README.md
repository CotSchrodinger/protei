# Protei — UI-автотесты (Selenium + JUnit 5)

Автотесты для страницы `qa-test.html` с двумя формами:

- **Форма авторизации** — вход по E-Mail и паролю (валидные данные: `test@protei.ru` / `test`);
- **Форма добавления данных** — открывается после успешного входа: E-Mail, имя, пол, чекбоксы, радиокнопки и таблица с добавленными записями.

## Стек

- Java 17
- Gradle (wrapper)
- JUnit 5 (Jupiter)
- Selenium 4 — драйвер браузера скачивается автоматически через встроенный Selenium Manager (отдельный chromedriver не нужен)

Требуется установленный **Google Chrome**.

## Архитектура

Применён паттерн **Page Object** (+ Fluent API) и фабрика драйверов.

```
src/test/
├── java/ru/protei/qa/
│   ├── driver/
│   │   └── DriverFactory.java   — ThreadLocal-фабрика WebDriver, конфиг Chrome
│   ├── pages/
│   │   ├── BasePage.java        — общие действия и явные ожидания
│   │   ├── AuthPage.java        — форма авторизации
│   │   └── DataFormPage.java    — форма добавления данных + чтение таблицы
│   └── tests/
│       ├── BaseTest.java        — setUp/tearDown, открытие страницы из ресурсов
│       ├── AuthTests.java       — сценарии авторизации
│       └── DataFormTests.java   — сценарии добавления данных
└── resources/
    └── qa-test.html             — тестируемая страница (тесты самодостаточны)
```

Принципы:

- **Локаторы инкапсулированы** в Page Object — тесты оперируют действиями, а не вёрсткой.
- **Только явные ожидания** (`WebDriverWait`), implicit wait не используется.
- **Изоляция тестов** — на каждый тест поднимается свежий браузер (`@BeforeEach`/`@AfterEach`).
- Тестовая страница лежит в ресурсах, путь не привязан к конкретной машине.

## Запуск

```bash
# все тесты (headless по умолчанию)
./gradlew test

# с видимым браузером
./gradlew test -Dheadless=false

# отчёт
open build/reports/tests/test/index.html
```