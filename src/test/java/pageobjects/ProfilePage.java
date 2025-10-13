package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import io.qameta.allure.Step;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProfilePage extends BasePage {

    // Локаторы
    private final By profileNavLink = By.xpath(".//a[contains(@class, 'Account_link_active')]");
    private final By logOutLink = By.xpath(".//button[text()='Выход']");
    private final By modalOverlay = By.xpath(".//div[starts-with(@class, 'App_App')]/div/div[starts-with(@class, 'Modal_modal_overlay')]");
    private final By textOnProfilePage = By.xpath(".//nav/p[text()='В этом разделе вы можете изменить свои персональные данные']");
    private final By constructorButton = By.xpath(".//p[text()='Конструктор']");
    private final By logo = By.xpath(".//div/a[@href='/']");

    public ProfilePage(WebDriver driver) {
        super(driver);
    }

    @Step("Ожидание видимости формы авторизации")
    public void waitAuthFormVisible() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(profileNavLink));
    }

    @Step("Ожидание исчезновения модального окна")
    public void waitForInvisibilityModalOverlay() {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(modalOverlay));
    }

    @Step("Нажатие на кнопку 'Выход'")
    public void clickLogoutButton() {
        waitForInvisibilityModalOverlay();
        wait.until(ExpectedConditions.elementToBeClickable(logOutLink)).click();
    }

    @Step("Нажатие на кнопку 'Конструктор'")
    public void clickConstructorButton() {
        wait.until(ExpectedConditions.elementToBeClickable(constructorButton)).click();
    }

    @Step("Нажатие на логотип")
    public void clickLogo() {
        wait.until(ExpectedConditions.elementToBeClickable(logo)).click();
    }

    @Step("Ожидание загрузки страницы профиля")
    public void waitForLoad() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(textOnProfilePage));
    }

    @Step("Проверка что страница профиля загружена")
    public boolean isPageLoaded() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(textOnProfilePage)).isDisplayed();
    }

    @Step("Проверка что кнопка выхода отображается")
    public boolean isLogoutButtonDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(logOutLink)).isDisplayed();
    }
}