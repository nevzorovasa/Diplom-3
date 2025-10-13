package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import io.qameta.allure.Step;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ForgotPassPage extends BasePage {

    // Локаторы
    private final By inputEmail = By.xpath(".//div[./label[text()='Email']]/input[@name='name']");
    private final By recoverButton = By.xpath(".//form/button[text()='Восстановить']");
    private final By recoverPassword = By.xpath(".//main/div/h2[text()='Восстановление пароля']");
    private final By authLink = By.xpath(".//a[starts-with(@class,'Auth_link')]");
    private final By modalOverlay = By.xpath(".//div[starts-with(@class, 'App_App')]/div[starts-with(@class, 'Modal_modal')]");
    private final By loginButton = By.xpath(".//div/p/a[@href = '/login' and text() = 'Войти']");

    public ForgotPassPage(WebDriver driver) {
        super(driver);
    }

    @Step("Ввод email для восстановления: {email}")
    public void setEmail(String email) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(inputEmail)).sendKeys(email);
    }

    @Step("Нажатие на кнопку 'Восстановить'")
    public void clickRecoverButton() {
        wait.until(ExpectedConditions.elementToBeClickable(recoverButton)).click();
    }

    @Step("Нажатие на кнопку 'Войти'")
    public void clickLoginButton() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
        waitForInvisibilityModalOverlay();
    }

    @Step("Нажатие на auth link")
    public void clickAuthLink() {
        waitForInvisibilityModalOverlay();
        wait.until(ExpectedConditions.elementToBeClickable(authLink)).click();
    }

    @Step("Ожидание исчезновения модального окна")
    public void waitForInvisibilityModalOverlay() {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(modalOverlay));
    }

    @Step("Восстановление пароля для email: {email}")
    public void recoverPassword(String email) {
        setEmail(email);
        clickRecoverButton();
    }

    @Step("Ожидание загрузки страницы восстановления пароля")
    public void waitForLoad() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(recoverPassword));
    }

    @Step("Проверка что страница восстановления пароля загружена")
    public boolean isPageLoaded() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(recoverPassword)).isDisplayed();
    }

    @Step("Нажатие на ссылку 'Войти' (основной метод для тестов)")
    public void clickLoginLink() {
        // Используем тот локатор, который работает в текущей версии приложения
        try {
            // Пробуем сначала найти и нажать на кнопку "Войти"
            clickLoginButton();
        } catch (Exception e) {
            // Если не нашли, пробуем auth link
            System.out.println("Кнопка 'Войти' не найдена, пробуем auth link");
            clickAuthLink();
        }
    }
}