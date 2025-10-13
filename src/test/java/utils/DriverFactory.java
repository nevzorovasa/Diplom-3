package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import java.time.Duration;

public class DriverFactory {

    public static WebDriver getDriver(String browserName) {
        ChromeOptions options = new ChromeOptions();

        // Опции для стабильности
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-gpu");
        options.addArguments("--disable-extensions");
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.addArguments("--user-agent=Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36");
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
        options.setExperimentalOption("useAutomationExtension", false);

        WebDriver driver;

        switch (browserName.toLowerCase()) {
            case "chrome":
                System.setProperty("webdriver.chrome.driver", "C:/Users/sofi_/Downloads/chromedriver-win64 (1)/chromedriver-win64/chromedriver.exe");
                driver = new ChromeDriver(options);
                break;

            case "yandex":
                // Для Windows
                String yandexPath = "C:/Program Files (x86)/Yandex/YandexBrowser/Application/browser.exe";
                options.setBinary(yandexPath);
                System.setProperty("webdriver.chrome.driver", "C:/Users/sofi_/Downloads/chromedriver-win64/chromedriver-win64/chromedriver.exe");
                driver = new ChromeDriver(options);
                break;

            default:
                throw new RuntimeException("Неподдерживаемый браузер: " + browserName);
        }

        // Настраиваем таймауты
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        driver.manage().window().maximize();

        return driver;
    }
}
