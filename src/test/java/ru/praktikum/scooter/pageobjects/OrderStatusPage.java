package ru.praktikum.scooter.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OrderStatusPage {

    private final WebDriver driver;

    // Сообщение "Такого заказа нет"
    private final By notFoundMessage = By.xpath("//img[contains(@src, 'not-found')] | //h2[text()='Такого заказа нет'] | //p[contains(text(), 'не найден')]");

    public OrderStatusPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isOrderNotFoundDisplayed() {
        return !driver.findElements(notFoundMessage).isEmpty();
    }

    public String getNotFoundText() {
        return driver.findElement(notFoundMessage).getText();
    }
}