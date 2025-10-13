package tests;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.openqa.selenium.WebDriver;
import pageobjects.*;
import steps.UserSteps;
import models.User;
import utils.DriverFactory;
import utils.Endpoints;
import io.restassured.response.Response;
import static org.junit.jupiter.api.Assertions.*;

public class RegistrationTest {
    private WebDriver driver;
    private MainPage mainPage;
    private LoginPage loginPage;
    private RegistrationPage registrationPage;
    private UserSteps userSteps;

    @BeforeEach
    public void setUp() {
        userSteps = new UserSteps();
    }

    public void initDriver(String browser) {
        driver = DriverFactory.getDriver(browser);
        driver.get(Endpoints.MAIN_PAGE);

        mainPage = new MainPage(driver);
        loginPage = new LoginPage(driver);
        registrationPage = new RegistrationPage(driver);
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @ParameterizedTest(name = "Успешная регистрация в браузере: {0}")
    @ValueSource(strings = {"chrome", "yandex"})
    @DisplayName("Успешная регистрация")
    public void testSuccessfulRegistration(String browser) {

        initDriver(browser);

        String name = "user_" + System.currentTimeMillis();
        String email = "mail_" + System.currentTimeMillis() + "@mail.ru";
        String password = "12345678";

        mainPage.clickAccountButton();
        loginPage.clickRegistrationLink();
        registrationPage.waitForLoad();
        registrationPage.register(name, email, password);

        assertTrue(loginPage.isLoginFormDisplayed(),
                "После успешной регистрации должна отображаться форма логина");

        User user = new User(email, password, name);
        Response loginResponse = userSteps.loginUser(user);
        String accessToken = userSteps.getAccessToken(loginResponse);

        if (accessToken != null) {
            userSteps.deleteUser(accessToken);
        }
    }

    @ParameterizedTest(name = "Ошибка регистрации в браузере: {0}")
    @ValueSource(strings = {"chrome", "yandex"})
    @DisplayName("Ошибка при коротком пароле")
    public void testRegistrationWithInvalidPassword(String browser) {

        initDriver(browser);

        String name = "user_" + System.currentTimeMillis();
        String email = "mail_" + System.currentTimeMillis() + "@mail.ru";
        String invalidPassword = "12345";

        mainPage.clickAccountButton();
        loginPage.clickRegistrationLink();
        registrationPage.waitForLoad();
        registrationPage.register(name, email, invalidPassword);

        assertTrue(registrationPage.isPasswordErrorDisplayed(),
                "Должно отображаться сообщение об ошибке пароля");

        String errorText = registrationPage.getErrorMessage();
        assertEquals("Некорректный пароль", errorText,
                "Текст ошибки должен быть 'Некорректный пароль'");
    }
}