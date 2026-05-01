package ru.praktikum.scooter.tests;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import ru.praktikum.scooter.BaseTest;
import ru.praktikum.scooter.pageobjects.MainPage;
import ru.praktikum.scooter.pageobjects.OrderPage;

import static org.junit.Assert.assertTrue;

@RunWith(Parameterized.class)
public class OrderTest extends BaseTest {

    private final String name;
    private final String surname;
    private final String address;
    private final String metro;
    private final String phone;
    private final String date;
    private final String rentalPeriod;
    private final String color;
    private final String comment;

    public OrderTest(String name, String surname, String address, String metro, String phone,
                     String date, String rentalPeriod, String color, String comment) {
        this.name = name;
        this.surname = surname;
        this.address = address;
        this.metro = metro;
        this.phone = phone;
        this.date = date;
        this.rentalPeriod = rentalPeriod;
        this.color = color;
        this.comment = comment;
    }

    @Parameterized.Parameters(name =  "Тестовые данные: \"{0}\", \"{1}\", \"{2}\", \"{3}\", \"{4}\", \"{5}\", \"{6}\", \"{7}\", \"{8}\"")
    public static Object[][] data() {
        return new Object[][]{
                {"Иван", "Иванов", "Москва, ул. Ленина 10", "Черкизовская", "+79161234567",
                        "30.05.2026", "трое суток", "жемчуг", "Позвоните за 30 минут"},
                {"Анна", "Смирнова", "Москва, проспект Мира 15", "Сокольники", "+79261234567",
                        "01.06.2026", "пятеро суток", "безысходность", ""}
        };
    }

    @Test
    public void testOrderFromHeader() {
        performOrder(true);
    }

    @Test
    public void testOrderFromFooter() {
        performOrder(false);
    }

    private void performOrder(boolean fromHeader) {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickCookieButton();
        OrderPage orderPage = new OrderPage(driver);

        if (fromHeader) {
            mainPage.clickOrderButtonHeader();
        } else {
            mainPage.clickOrderButtonFooter();
        }

        orderPage.fillFirstStep(name, surname, address, metro, phone);
        orderPage.fillSecondStep(date, rentalPeriod, color, comment);
        orderPage.confirmOrder();

        assertTrue("Окно об успешном создании заказа не появилось", orderPage.isOrderSuccessDisplayed());
    }
}