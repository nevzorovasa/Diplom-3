package tests;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.openqa.selenium.WebDriver;
import pageobjects.MainPage;
import utils.DriverFactory;
import utils.Endpoints;
import static org.junit.jupiter.api.Assertions.*;

public class ConstructorTest {
    private WebDriver driver;
    private MainPage mainPage;

    public void initDriver(String browser) {
        driver = DriverFactory.getDriver(browser);
        driver.get(Endpoints.MAIN_PAGE);
        mainPage = new MainPage(driver);

        assertTrue(mainPage.isMainPageLoaded(), "Главная страница должна быть загружена");
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @ParameterizedTest(name = "Переход в раздел 'Соусы' в браузере: {0}")
    @ValueSource(strings = {"chrome", "yandex"})
    @DisplayName("Переход в раздел 'Соусы'")
    public void testTransitionToSaucesSection(String browser) {
        initDriver(browser);

        assertTrue(mainPage.isBunsSectionActive(), "Изначально должен быть активен раздел 'Булки'");

        mainPage.clickSaucesButton();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        assertTrue(mainPage.isSaucesSectionActive(), "После клика должен быть активен раздел 'Соусы'");
    }

    @ParameterizedTest(name = "Переход в раздел 'Начинки' в браузере: {0}")
    @ValueSource(strings = {"chrome", "yandex"})
    @DisplayName("Переход в раздел 'Начинки'")
    public void testTransitionToFillingsSection(String browser) {
        initDriver(browser);

        assertTrue(mainPage.isBunsSectionActive(), "Изначально должен быть активен раздел 'Булки'");

        mainPage.clickFillingsButton();

        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        assertTrue(mainPage.isFillingsSectionActive(), "После клика должен быть активен раздел 'Начинки'");
    }

    @ParameterizedTest(name = "Переход в раздел 'Булки' в браузере: {0}")
    @ValueSource(strings = {"chrome", "yandex"})
    @DisplayName("Переход в раздел 'Булки'")
    public void testTransitionToBunsSection(String browser) {
        initDriver(browser);

        mainPage.clickSaucesButton();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        assertTrue(mainPage.isSaucesSectionActive(), "Должен быть активен раздел 'Соусы'");

        mainPage.clickBunsButton();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        assertTrue(mainPage.isBunsSectionActive(), "После клика должен быть активен раздел 'Булки'");
    }


}