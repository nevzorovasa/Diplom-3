package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import io.qameta.allure.Step;

public class RegistrationPage extends BasePage {

    // Локаторы
    private final By regTitle = By.xpath(".//h2[text()='Регистрация']");
    private final By inputs = By.xpath(".//input[@class='text input__textfield text_type_main-default']");
    private final By registerButton = By.xpath(".//button[text()='Зарегистрироваться']");
    private final By errorMessage = By.xpath(".//p[text()='Некорректный пароль']");
    private final By authButton = By.xpath(".//a[@class='Auth_link__1fOlj']");
    private final By registerText = By.xpath(".//div/h2[text()='Регистрация']");

    public RegistrationPage(WebDriver driver) {
        super(driver);
    }

    @Step("Заполнение регистрационной формы: имя '{name}', email '{email}', пароль '{password}'")
    public void fillRegistrationForm(String name, String email, String password) {
        setName(name);
        setEmail(email);
        setPassword(password);
    }

    @Step("Заполнение имени: {name}")
    public void setName(String name) {
        driver.findElements(inputs).get(0).sendKeys(name);
    }

    @Step("Заполнение email: {email}")
    public void setEmail(String email) {
        driver.findElements(inputs).get(1).sendKeys(email);
    }

    @Step("Заполнение пароля: {password}")
    public void setPassword(String password) {
        driver.findElements(inputs).get(2).sendKeys(password);
    }

    @Step("Нажатие на кнопку 'Зарегистрироваться'")
    public void clickRegisterButton() {
        wait.until(ExpectedConditions.elementToBeClickable(registerButton)).click();
    }

    @Step("Выполнение полной регистрации")
    public void register(String name, String email, String password) {
        fillRegistrationForm(name, email, password);
        clickRegisterButton();
    }

    @Step("Проверка отображения ошибки пароля")
    public boolean isPasswordErrorDisplayed() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessage));
        return driver.findElement(errorMessage).isDisplayed();
    }

    @Step("Получение текста ошибки")
    public String getErrorMessage() {
        return driver.findElement(errorMessage).getText();
    }

    @Step("Ожидание загрузки страницы регистрации")
    public void waitForLoad() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(registerText));
    }

    @Step("Проверка что страница регистрации загружена")
    public boolean isPageLoaded() {
        return driver.findElement(registerText).isDisplayed();
    }


    @Step("Нажатие на ссылку 'Войти' на странице регистрации")
    public void clickLoginLink() {
        wait.until(ExpectedConditions.elementToBeClickable(authButton)).click();
    }
}