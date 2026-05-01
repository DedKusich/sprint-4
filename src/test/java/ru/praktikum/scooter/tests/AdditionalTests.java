package ru.praktikum.scooter.tests;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import ru.praktikum.scooter.BaseTest;
import ru.praktikum.scooter.pageobjects.MainPage;
import ru.praktikum.scooter.pageobjects.OrderPage;
import ru.praktikum.scooter.pageobjects.OrderStatusPage;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

@RunWith(Parameterized.class)
public class AdditionalTests extends BaseTest {

    private final String fieldName;
    private final String invalidValue;
    private final String expectedErrorText;
    private final String orderNumber;

    public AdditionalTests(String fieldName, String invalidValue, String expectedErrorText, String orderNumber) {
        this.fieldName = fieldName;
        this.invalidValue = invalidValue;
        this.expectedErrorText = expectedErrorText;
        this.orderNumber = orderNumber;
    }

    @Parameterized.Parameters(name =  "Тестовые данные: \"{0}\", \"{1}\", \"{2}\", \"{3}\"")
    public static Object[][] negativeData() {
        return new Object[][]{
                {"Имя", "", "Введите корректное имя", "9999999"},
                {"Фамилия", "", "Введите корректную фамилию", "9999999"},
                {"Адрес", "", "Введите корректный адрес", "9999999"},
                {"Телефон", "123", "Введите корректный номер", "9999999"},
                {"Телефон", "", "Введите корректный номер", "9999999"}
        };
    }


    @Test
    public void testScooterLogoLeadsToMainPage() {
        MainPage mainPage = new MainPage(driver);

        mainPage.clickOrderButtonHeader();
        mainPage.clickScooterLogo();

        String currentUrl = mainPage.getCurrentUrl();
        assertTrue("Логотип Самоката должен вести на главную страницу",
                currentUrl.equals(String.format("%s/", MainPage.ROOT_URL)) ||
                        currentUrl.equals(MainPage.ROOT_URL));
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
        MainPage mainPage = new MainPage(driver);
        mainPage.clickOrderStatusButton();
        mainPage.fillOrderNumber(orderNumber);
        OrderStatusPage statusPage = new OrderStatusPage(driver);
        assertTrue("Должно отобразиться сообщение, что заказ не найден",
                statusPage.isOrderNotFoundDisplayed());
    }

    @Test
    public void testInvalidFieldShowsError() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickOrderButtonHeader();
        OrderPage orderPage = new OrderPage(driver);

        orderPage.fillInputFieldText(fieldName, invalidValue);
        orderPage.nextButtonClick();

        String errorText = orderPage.getInputFieldErrorText(fieldName);
        assertTrue(String.format("Неверное сообщение об ошибке для поля \"%s\", получили: \"%s\"", fieldName, errorText),
                errorText.contains(expectedErrorText));
    }
}