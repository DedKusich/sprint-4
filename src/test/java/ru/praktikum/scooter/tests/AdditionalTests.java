package ru.praktikum.scooter.tests;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import ru.praktikum.scooter.BaseTest;
import ru.praktikum.scooter.pageobjects.MainPage;
import ru.praktikum.scooter.pageobjects.OrderStatusPage;

import java.time.Duration;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

@RunWith(Parameterized.class)
public class AdditionalTests extends BaseTest {

    private final String fieldName;
    private final String invalidValue;
    private final String expectedErrorText;
    private final By errorTextLocator = By.xpath(".//following-sibling::div[contains(@class, 'Input_ErrorMessage__3HvIb')]");

    public AdditionalTests(String fieldName, String invalidValue, String expectedErrorText) {
        this.fieldName = fieldName;
        this.invalidValue = invalidValue;
        this.expectedErrorText = expectedErrorText;
    }

    @Parameterized.Parameters(name =  "{0}")
    public static Object[][] negativeData() {
        return new Object[][]{
                {"Имя", "", "Введите корректное имя"},
                {"Фамилия", "", "Введите корректную фамилию"},
                {"Адрес", "", "Введите корректный адрес"},
                {"Телефон", "123", "Введите корректный номер"},
                {"Телефон", "", "Введите корректный номер"}
        };
    }


    @Test
    public void testScooterLogoLeadsToMainPage() {
        MainPage mainPage = new MainPage(driver);

        mainPage.clickOrderButtonHeader();
        mainPage.clickScooterLogo();

        String currentUrl = mainPage.getCurrentUrl();
        assertTrue("Логотип Самоката должен вести на главную страницу",
                currentUrl.equals("https://qa-scooter.praktikum-services.ru/") ||
                        currentUrl.equals("https://qa-scooter.praktikum-services.ru"));
    }

    @Test
    public void testYandexLogoOpensInNewTab() {
        MainPage mainPage = new MainPage(driver);

        mainPage.clickYandexLogo();

        assertEquals("Должно открыться 2 вкладки", 2, mainPage.getNumberOfTabs());

        mainPage.switchToNewTab();

        String currentUrl = mainPage.getCurrentUrl();
        assertTrue("В новой вкладке должен был открыться Яндекс", currentUrl.contains("dzen.ru"));
    }

    @Test
    public void testOrderNotFoundMessage() {
        driver.get("https://qa-scooter.praktikum-services.ru/track");

        driver.findElement(By.xpath("//input[@placeholder='Введите номер заказа']"))
                .sendKeys("999999");

        driver.findElement(By.xpath("//button[text()='Посмотреть']")).click();

        OrderStatusPage statusPage = new OrderStatusPage(driver);
        assertTrue("Должно отобразиться сообщение, что заказ не найден",
                statusPage.isOrderNotFoundDisplayed());
    }

    @Test
    public void testInvalidFieldShowsError() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickOrderButtonHeader();
        WebElement element = null;
        switch (fieldName) {
            case "Имя":
                element = driver.findElement(By.xpath("//input[@placeholder='* Имя']"));
                break;
            case "Фамилия":
                element = driver.findElement(By.xpath("//input[@placeholder='* Фамилия']"));
                break;
            case "Адрес":
                element = driver.findElement(By.xpath("//input[@placeholder='* Адрес: куда привезти заказ']"));
                break;
            case "Телефон":
                element = driver.findElement(By.xpath("//input[@placeholder='* Телефон: на него позвонит курьер']"));
                break;
        }
        Assert.assertNotNull(element);
        element.sendKeys(invalidValue);

        driver.findElement(By.xpath("//button[text()='Далее']")).click();

        String errorText = element.findElement(errorTextLocator).getText();
        assertTrue("Неверное сообщение об ошибке для поля " + fieldName + ", получили: " + errorText,
                errorText.contains(expectedErrorText));
    }
}