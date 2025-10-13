package pageobjects;

import org.openqa.selenium.*;
import io.qameta.allure.Step;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainPage extends BasePage {

    // Локаторы
    private final By logo = By.xpath(".//div/a[@href='/']");
    private final By placeAnOrderButton = By.xpath(".//button[text()='Оформить заказ']");
    private final By accountButton = By.xpath(".//a[@href='/account']");
    private final By loginButton = By.xpath(".//button[text()='Войти в аккаунт']");
    private final By constructorButton = By.xpath(".//p[text()='Конструктор']");
    public final By saucesButton = By.xpath("//span[@class='text text_type_main-default'][text()='Соусы']");
    private final By bunsButton = By.xpath(".//span[text()='Булки']");
    private final By fillingsButton = By.xpath(".//span[text()='Начинки']");
    private final By textBurgerMainPage = By.xpath(".//section/h1[text()='Соберите бургер']");
    private final By activityTopping = By.xpath("//div[starts-with(@class,'tab_tab__1SPyG tab_tab_type_current__2BEPc')]//span");
    private final By bunsImg = By.xpath(".//img[@alt='Краторная булка N-200i']");
    private final By bunsText = By.xpath(".//h2[text()='Булки']");
    private final By saucesImg = By.xpath(".//p[text()='Соус с шипами Антарианского плоскоходца']");
    private final By fillingsImg = By.xpath(".//img[@alt='Плоды Фалленианского дерева']");
    private final By loadingAnimation = By.xpath(".//img[@src='./static/media/loading.89540200.svg' and @alt='loading animation']");

    public MainPage(WebDriver driver) {
        super(driver);
    }

    @Step("Нажатие на кнопку 'Войти в аккаунт'")
    public void clickLoginButton() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
        waitForInvisibilityLoadingAnimation();
    }

    @Step("Нажатие на кнопку 'Личный кабинет'")
    public void clickAccountButton() {
        wait.until(ExpectedConditions.elementToBeClickable(accountButton)).click();
        waitForInvisibilityLoadingAnimation();
    }

    @Step("Нажатие на логотип")
    public void clickLogo() {
        wait.until(ExpectedConditions.elementToBeClickable(logo)).click();
        waitForInvisibilityLoadingAnimation();
    }

    @Step("Нажатие на кнопку 'Конструктор'")
    public void clickConstructorButton() {
        wait.until(ExpectedConditions.elementToBeClickable(constructorButton)).click();
        waitForInvisibilityLoadingAnimation();
    }

    @Step("Нажатие на раздел 'Булки'")
    public void clickBunsButton() {
        WebElement bunsElement = wait.until(ExpectedConditions.elementToBeClickable(bunsButton));
        bunsElement.click();
    }

    @Step("Нажатие на раздел 'Соусы'")
    public void clickSaucesButton() {
        WebElement saucesElement = wait.until(ExpectedConditions.elementToBeClickable(saucesButton));
        saucesElement.click();
    }




    @Step("Проверка активного раздела 'Булки'")
    public void checkActiveBunsSection() {
        String activeSection = wait.until(ExpectedConditions.visibilityOfElementLocated(activityTopping)).getText();
        assertEquals("Булки", activeSection, "Активным должен быть раздел 'Булки'");
    }

    @Step("Проверка активного раздела 'Соусы'")
    public void checkActiveSaucesSection() {
        String activeSection = wait.until(ExpectedConditions.visibilityOfElementLocated(activityTopping)).getText();
        assertEquals("Соусы", activeSection, "Активным должен быть раздел 'Соусы'");
    }

    @Step("Проверка активного раздела 'Начинки'")
    public void checkActiveFillingsSection() {
        String activeSection = wait.until(ExpectedConditions.visibilityOfElementLocated(activityTopping)).getText();
        assertEquals("Начинки", activeSection, "Активным должен быть раздел 'Начинки'");
    }

    @Step("Проверка что главная страница загружена")
    public boolean isMainPageLoaded() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(textBurgerMainPage)).isDisplayed();
    }

    @Step("Проверка что кнопка 'Оформить заказ' отображается")
    public boolean isPlaceOrderButtonDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(placeAnOrderButton)).isDisplayed();
    }

    @Step("Ожидание загрузки раздела 'Булки'")
    public void waitForBunsSectionLoaded() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(bunsImg));
        wait.until(ExpectedConditions.visibilityOfElementLocated(bunsText));
    }

    @Step("Ожидание загрузки раздела 'Соусы'")
    public void waitForSaucesSectionLoaded() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(saucesImg));
        waitForPageReady();
    }

    @Step("Ожидание загрузки раздела 'Начинки'")
    public void waitForFillingsSectionLoaded() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(fillingsImg));
        waitForPageReady();
    }

    @Step("Ожидание исчезновения анимации загрузки")
    public void waitForInvisibilityLoadingAnimation() {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(loadingAnimation));
        waitForPageReady();
    }

    @Step("Ожидание полной загрузки страницы")
    public void waitForPageReady() {
        wait.until(driver -> {
            String readyState = ((JavascriptExecutor) driver).executeScript("return document.readyState").toString();
            return readyState.equals("complete");
        });
    }

    @Step("Проверка что кнопка 'Войти в аккаунт' отображается")
    public boolean isLoginButtonDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(loginButton)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Получение текста активного раздела")
    public String getActiveSectionText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(activityTopping)).getText();
    }

    @Step("Проверка что раздел 'Булки' активен")
    public boolean isBunsSectionActive() {
        return "Булки".equals(getActiveSectionText());
    }

    @Step("Проверка что раздел 'Соусы' активен")
    public boolean isSaucesSectionActive() {
        return "Соусы".equals(getActiveSectionText());
    }

    @Step("Проверка что раздел 'Начинки' активен")
    public boolean isFillingsSectionActive() {
        return "Начинки".equals(getActiveSectionText());
    }

    @Step("Нажатие на раздел 'Начинки'")
    public void clickFillingsButton() {
        // Сначала прокручиваем к элементу
        scrollToFillings();

        WebElement fillingsElement = wait.until(ExpectedConditions.elementToBeClickable(fillingsButton));

        // Пробуем разные способы клика
        try {
            // Способ 1: Обычный клик
            fillingsElement.click();
        } catch (ElementClickInterceptedException e) {
            try {
                // Способ 2: JavaScript клик
                System.out.println("Обычный клик не сработал, используем JavaScript...");
                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript("arguments[0].click();", fillingsElement);
            } catch (Exception jsException) {
                // Способ 3: Actions клик
                System.out.println("JavaScript клик не сработал, используем Actions...");
                new Actions(driver)
                        .moveToElement(fillingsElement)
                        .click()
                        .perform();
            }
        }

        // Ждем применения клика
        try {
            Thread.sleep(500);
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
        }
    }

    @Step("Прокрутка к разделу 'Начинки'")
    public void scrollToFillings() {
        try {
            WebElement element = driver.findElement(fillingsButton);
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);

            // Даем время для прокрутки
            Thread.sleep(500);
        } catch (Exception e) {
            System.out.println("Ошибка при прокрутке к начинкам: " + e.getMessage());
        }
    }
}