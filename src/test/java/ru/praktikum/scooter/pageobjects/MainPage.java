package ru.praktikum.scooter.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Objects;
import java.util.Set;

public class MainPage {
    public static final String ROOT_URL = "https://qa-scooter.praktikum-services.ru";

    private final WebDriver driver;

    private final By cookieButton = By.className("App_CookieButton__3cvqF");

    // Раздел "Вопросы о важном"
    private final By accordionHeaders = By.className("accordion__heading");
    private final By accordionPanel = By.xpath(".//parent::div/following-sibling::div[@class='accordion__panel']");

    // Кнопки "Заказать"
    private final By orderButtonHeader = By.xpath("//button[@class='Button_Button__ra12g' and text()='Заказать']");
    private final By orderButtonFooter = By.xpath("//div[contains(@class, 'Home_FinishButton')]//button[text()='Заказать']");

    // Логотипы
    private final By scooterLogo = By.className("Header_LogoScooter__3lsAR");
    private final By yandexLogo = By.className("Header_LogoYandex__3TSOI");

    private final By orderStatusButton = By.className("Header_Link__1TAG7");
    private final By orderStatusInputField = By.className("Input_Input__1iN_Z");
    private final By orderStatusGoButton = By.className("Header_Button__28dPO");


    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickCookieButton() {
        WebElement button = driver.findElement(cookieButton);
        button.click();
    }

    public void clickAccordionHeader(int index) {
        WebElement header = driver.findElements(accordionHeaders).get(index);
        header.click();
    }

    public String getAccordionPanelText(int index) {
        WebElement header = driver.findElements(accordionHeaders).get(index);
        WebElement panel = header.findElement(accordionPanel);
        return panel.getText();
    }

    public boolean isAccordionPanelDisplayed(int index) {
        WebElement header = driver.findElements(accordionHeaders).get(index);
        WebElement panel = header.findElement(accordionPanel);
        return panel.isDisplayed();
    }

    public void clickOrderButtonHeader() {
        driver.findElement(orderButtonHeader).click();
    }

    public void clickOrderButtonFooter() {
        WebElement footerButton = driver.findElement(orderButtonFooter);
        footerButton.click();
    }

    public void clickScooterLogo() {
        driver.findElement(scooterLogo).click();
    }

    public void clickYandexLogo() {
        driver.findElement(yandexLogo).click();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public int getNumberOfTabs() {
        return driver.getWindowHandles().size();
    }

    public void switchToNewTab() {
        String originalTab = driver.getWindowHandle();
        Set<String> allTabs = driver.getWindowHandles();
        for (String tab : allTabs) {
            if (!tab.equals(originalTab)) {
                driver.switchTo().window(tab);
                break;
            }
        }
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(12));

        wait.until(driver -> {
            String url = Objects.requireNonNull(driver.getCurrentUrl()).toLowerCase();
            return url.contains("dzen.ru");
        });
    }

    public void clickOrderStatusButton() {
        driver.findElement(orderStatusButton).click();
    }

    public void fillOrderNumber(String orderNumber) {
        driver.findElement(orderStatusInputField).sendKeys(orderNumber);

        WebElement orderStatusGoButtonElement = driver.findElement(orderStatusGoButton);

        new WebDriverWait(driver, Duration.ofSeconds(10)).until(driver -> orderStatusGoButtonElement.isDisplayed());
        orderStatusGoButtonElement.click();
    }
}