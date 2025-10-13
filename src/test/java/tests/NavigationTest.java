package tests;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import pageobjects.*;
import steps.UserSteps;
import models.User;
import utils.DriverFactory;
import utils.Endpoints;
import io.restassured.response.Response;
import static org.junit.jupiter.api.Assertions.*;

public class NavigationTest {
    private WebDriver driver;
    private MainPage mainPage;
    private LoginPage loginPage;
    private ProfilePage profilePage;
    private UserSteps userSteps;

    private String email;
    private String password;
    private String name;

    @BeforeEach
    public void setUp() {
        userSteps = new UserSteps();
    }

    public void initDriver(String browser) {
        driver = DriverFactory.getDriver(browser);
        driver.get(Endpoints.MAIN_PAGE);

        mainPage = new MainPage(driver);
        loginPage = new LoginPage(driver);
        profilePage = new ProfilePage(driver);
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @ParameterizedTest(name = "Переход в личный кабинет в браузере: {0}")
    @ValueSource(strings = {"chrome", "yandex"})
    @DisplayName("Переход по клику на «Личный кабинет»")
    public void testNavigateToPersonalAccount(String browser) {
        initDriver(browser);

        mainPage.clickAccountButton();
        loginPage.waitForLoad();

        assertTrue(loginPage.isLoginFormDisplayed(),
                "При переходе в личный кабинет без авторизации должна открыться страница логина");
    }

    @ParameterizedTest(name = "Переход в конструктор из личного кабинета в браузере: {0}")
    @ValueSource(strings = {"chrome", "yandex"})
    @DisplayName("Переход по клику на «Конструктор» из личного кабинета")
    public void testNavigateFromProfileToConstructor(String browser) {
        initDriver(browser);

        createAndLoginUser();

        mainPage.clickAccountButton();
        profilePage.waitForLoad();

        assertTrue(profilePage.isPageLoaded(),
                "Страница профиля должна быть загружена");

        profilePage.clickConstructorButton();
        mainPage.waitForInvisibilityLoadingAnimation();

        assertTrue(mainPage.isMainPageLoaded(),
                "После нажатия на 'Конструктор' должна загрузиться главная страница");
    }

    @ParameterizedTest(name = "Переход по логотипу из личного кабинета в браузере: {0}")
    @ValueSource(strings = {"chrome", "yandex"})
    @DisplayName("Переход по клику на логотип Stellar Burgers")
    public void testNavigateFromProfileViaLogo(String browser) {
        initDriver(browser);

        createAndLoginUser();

        mainPage.clickAccountButton();
        profilePage.waitForLoad();

        assertTrue(profilePage.isPageLoaded(),
                "Страница профиля должна быть загружена");

        profilePage.clickLogo();
        mainPage.waitForInvisibilityLoadingAnimation();

        assertTrue(mainPage.isMainPageLoaded(),
                "После нажатия на логотип должна загрузиться главная страница");
    }

    @ParameterizedTest(name = "Выход из аккаунта в браузере: {0}")
    @ValueSource(strings = {"chrome", "yandex"})
    @DisplayName("Выход по кнопке «Выйти» в личном кабинете")
    public void testLogoutFromProfile(String browser) {
        initDriver(browser);

        createAndLoginUser();

        mainPage.clickAccountButton();
        profilePage.waitForLoad();
        profilePage.clickLogoutButton();
        mainPage.waitForInvisibilityLoadingAnimation();

        assertTrue(isLoginFormDisplayedOnCurrentPage(),
                "После выхода должна отображаться форма логина на текущей странице");
    }

    /**
     * Проверяет что форма логина отображается на текущей странице
     * (после выхода форма логина показывается на той же URL)
     */
    private boolean isLoginFormDisplayedOnCurrentPage() {
        try {
            // Даем время для отображения формы
            Thread.sleep(2000);

            // Пробуем разные локаторы формы логина на текущей странице
            By[] loginFormLocators = {
                    By.xpath(".//h2[text()='Вход']"),
                    By.xpath(".//form[.//input[@name='name']]"),
                    By.xpath(".//input[@name='name']"), // поле email
                    By.xpath(".//input[@name='Пароль']"), // поле пароля
                    By.xpath(".//button[text()='Войти']") // кнопка входа
            };

            for (By locator : loginFormLocators) {
                try {
                    if (driver.findElement(locator).isDisplayed()) {
                        System.out.println("Найден элемент логина: " + locator);
                        return true;
                    }
                } catch (Exception e) {
                    // Продолжаем пробовать следующий локатор
                }
            }
            return false;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return false;
        }
    }

    private void createAndLoginUser() {
        long timestamp = System.currentTimeMillis();
        name = "TestUser_" + timestamp;
        email = "test_" + timestamp + "@gmail.com";
        password = "12345678";

        User user = new User(email, password, name);
        Response createResponse = userSteps.createUser(user);
        assertEquals(200, createResponse.statusCode(),
                "Пользователь должен быть успешно создан через API");

        mainPage.clickAccountButton();
        loginPage.waitForLoad();
        loginPage.login(email, password);
        mainPage.waitForInvisibilityLoadingAnimation();

        assertTrue(mainPage.isPlaceOrderButtonDisplayed(),
                "После авторизации должна отображаться кнопка 'Оформить заказ'");

        cleanupUser();
    }


    private void cleanupUser() {
        try {
            User user = new User(email, password, name);
            Response loginResponse = userSteps.loginUser(user);
            String accessToken = userSteps.getAccessToken(loginResponse);
            if (accessToken != null) {
                userSteps.deleteUser(accessToken);
            }
        } catch (Exception e) {
            System.out.println("Ошибка при удалении пользователя: " + e.getMessage());
        }
    }
}