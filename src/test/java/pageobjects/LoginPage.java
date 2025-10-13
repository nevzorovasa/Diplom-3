package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import io.qameta.allure.Step;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage extends BasePage {

    private final By inputEmail = By.xpath(".//input[@name='name']");
    private final By inputPassword = By.xpath(".//input[@name='Пароль']");
    private final By loginButton = By.xpath(".//button[text()='Войти']");
    private final By registerButton = By.xpath(".//a[text()='Зарегистрироваться']");
    private final By entrance = By.xpath(".//main/div/h2[text()='Вход']");
    private final By forgotPasswordButton = By.xpath(".//a[@href='/forgot-password' and text()='Восстановить пароль']");
    private final By constructorButton = By.xpath(".//p[text()='Конструктор']");
    private final By logo = By.xpath(".//div/a[@href='/']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @Step("Ввод email: {email}")
    public void setEmail(String email) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(inputEmail)).sendKeys(email);
    }

    @Step("Ввод пароля: {password}")
    public void setPassword(String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(inputPassword)).sendKeys(password);
    }

    @Step("Нажатие на кнопку 'Войти'")
    public void clickLoginButton() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
    }

    @Step("Нажатие на ссылку 'Зарегистрироваться'")
    public void clickRegistrationLink() {
        wait.until(ExpectedConditions.elementToBeClickable(registerButton)).click();
    }

    @Step("Нажатие на ссылку 'Восстановить пароль'")
    public void clickForgotPasswordLink() {
        wait.until(ExpectedConditions.elementToBeClickable(forgotPasswordButton)).click();
    }

    @Step("Нажатие на кнопку 'Конструктор'")
    public void clickConstructorButton() {
        wait.until(ExpectedConditions.elementToBeClickable(constructorButton)).click();
    }

    @Step("Нажатие на логотип")
    public void clickLogo() {
        wait.until(ExpectedConditions.elementToBeClickable(logo)).click();
    }

    @Step("Авторизация пользователя: {email}")
    public void login(String email, String password) {
        setEmail(email);
        setPassword(password);
        clickLoginButton();
    }





    @Step("Проверка что находимся на странице логина")
    public boolean isOnLoginPage() {
        String currentUrl = driver.getCurrentUrl();
        return currentUrl.contains("/login") || isLoginFormDisplayed();
    }

    @Step("Проверка что форма логина отображается")
    public boolean isLoginFormDisplayed() {
        try {
            // Даем немного времени для возможной загрузки
            Thread.sleep(2000);
            return driver.findElement(entrance).isDisplayed();
        } catch (Exception e) {
            System.out.println("Форма логина не отображается сразу, проверяем через короткое ожидание...");
            try {
                // Короткое ожидание с меньшим таймаутом
                WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));
                return shortWait.until(ExpectedConditions.visibilityOfElementLocated(entrance)).isDisplayed();
            } catch (Exception e2) {
                System.out.println("Форма логина не найдена: " + e2.getMessage());
                return false;
            }
        }
    }

    @Step("Ожидание загрузки страницы логина")
    public void waitForLoad() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(entrance));
        } catch (Exception e) {
            System.out.println("Страница логина не загрузилась стандартным способом");
            // Fallback: проверяем URL
            String currentUrl = driver.getCurrentUrl();
            System.out.println("Текущий URL: " + currentUrl);
            if (currentUrl.contains("/login")) {
                System.out.println("Находимся на странице логина по URL, продолжаем...");
                return;
            }
            throw new RuntimeException("Не удалось загрузить страницу логина. Текущий URL: " + currentUrl);
        }
    }
}