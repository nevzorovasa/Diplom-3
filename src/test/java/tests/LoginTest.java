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

public class LoginTest {
    private WebDriver driver;
    private MainPage mainPage;
    private LoginPage loginPage;
    private RegistrationPage registrationPage;
    private ForgotPassPage forgotPassPage;
    private UserSteps userSteps;

    private String email;
    private String password;
    private String name;

    @BeforeEach
    public void setUp() {
        userSteps = new UserSteps();

        long timestamp = System.currentTimeMillis();
        name = "TestUser_" + timestamp;
        email = "test_" + timestamp + "@gmail.com";
        password = "12345678";

        User user = new User(email, password, name);
        Response createResponse = userSteps.createUser(user);

        if (createResponse.statusCode() != 200) {
            throw new RuntimeException("Не удалось создать тестового пользователя");
        }
    }

    public void initDriver(String browser) {
        driver = DriverFactory.getDriver(browser);
        driver.get(Endpoints.MAIN_PAGE);

        mainPage = new MainPage(driver);
        loginPage = new LoginPage(driver);
        registrationPage = new RegistrationPage(driver);
        forgotPassPage = new ForgotPassPage(driver);
    }

    @AfterEach
    public void tearDown() {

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

        if (driver != null) {
            driver.quit();
        }
    }

    @ParameterizedTest(name = "Вход через кнопку 'Войти в аккаунт' в браузере: {0}")
    @ValueSource(strings = {"chrome", "yandex"})
    @DisplayName("Вход по кнопке 'Войти в аккаунт' на главной")
    public void testLoginViaMainPageButton(String browser) {
        initDriver(browser);

        mainPage.clickLoginButton();
        loginPage.waitForLoad();
        loginPage.login(email, password);

        assertTrue(mainPage.isPlaceOrderButtonDisplayed(),
                "После успешного входа должна отображаться кнопка 'Оформить заказ'");
    }

    @ParameterizedTest(name = "Вход через кнопку 'Личный кабинет' в браузере: {0}")
    @ValueSource(strings = {"chrome", "yandex"})
    @DisplayName("Вход через кнопку 'Личный кабинет'")
    public void testLoginViaPersonalAccountButton(String browser) {
        initDriver(browser);

        mainPage.clickAccountButton();
        loginPage.waitForLoad();
        loginPage.login(email, password);

        assertTrue(mainPage.isPlaceOrderButtonDisplayed(),
                "После успешного входа должна отображаться кнопка 'Оформить заказ'");
    }

    @ParameterizedTest(name = "Вход через форму регистрации в браузере: {0}")
    @ValueSource(strings = {"chrome", "yandex"})
    @DisplayName("Вход через кнопку в форме регистрации")
    public void testLoginViaRegistrationForm(String browser) {
        initDriver(browser);

        mainPage.clickAccountButton();
        loginPage.waitForLoad();
        loginPage.clickRegistrationLink();
        registrationPage.waitForLoad();
        registrationPage.clickLoginLink();
        loginPage.login(email, password);

        assertTrue(mainPage.isPlaceOrderButtonDisplayed(),
                "После успешного входа должна отображаться кнопка 'Оформить заказ'");
    }

    @ParameterizedTest(name = "Вход через форму восстановления пароля в браузере: {0}")
    @ValueSource(strings = {"chrome", "yandex"})
    @DisplayName("Вход через кнопку в форме восстановления пароля")
    public void testLoginViaPasswordRecoveryForm(String browser) {
        initDriver(browser);

        mainPage.clickAccountButton();
        loginPage.waitForLoad();
        loginPage.clickForgotPasswordLink();
        forgotPassPage.waitForLoad();
        forgotPassPage.clickLoginLink();
        loginPage.login(email, password);

        assertTrue(mainPage.isPlaceOrderButtonDisplayed(),
                "После успешного входа должна отображаться кнопка 'Оформить заказ'");
    }
}