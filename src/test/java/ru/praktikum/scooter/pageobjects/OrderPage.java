package ru.praktikum.scooter.pageobjects;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class OrderPage {

    private final WebDriver driver;

    // Форма заказа
    private final By nameField = By.xpath("//input[@placeholder='* Имя']");
    private final By surnameField = By.xpath("//input[@placeholder='* Фамилия']");
    private final By addressField = By.xpath("//input[@placeholder='* Адрес: куда привезти заказ']");
    private final By metroStationField = By.xpath("//input[@placeholder='* Станция метро']");
    private final By phoneField = By.xpath("//input[@placeholder='* Телефон: на него позвонит курьер']");
    private final By errorTextLocator = By.xpath(".//following-sibling::div[contains(@class, 'Input_ErrorMessage__3HvIb')]");

    private final By nextButton = By.xpath("//button[text()='Далее']");

    // Про аренду
    private final By dateField = By.xpath("//input[@placeholder='* Когда привезти самокат']");
    private final By rentalPeriodDropdown = By.className("Dropdown-root");
    private final By blackColorCheckbox = By.id("black");
    private final By greyColorCheckbox = By.id("grey");
    private final By commentField = By.xpath("//input[@placeholder='Комментарий для курьера']");

    private final By orderButton = By.xpath("//button[@class='Button_Button__ra12g Button_Middle__1CSJM' and text()='Заказать']");

    // Окно подтверждения
    private final By confirmOrderButton = By.xpath("//button[text()='Да']");
    private final By successMessage = By.xpath("//div[text()='Заказ оформлен']");

    public OrderPage(WebDriver driver) {
        this.driver = driver;
    }

    public void fillFirstStep(String name, String surname, String address, String metro, String phone) {
        fillInputFieldText("имя", name);
        fillInputFieldText("фамилия", surname);
        fillInputFieldText("адрес", address);

        driver.findElement(metroStationField).click();
        driver.findElement(By.xpath("//div[text()='" + metro + "']")).click();

        fillInputFieldText("телефон", phone);
        nextButtonClick();
    }

    public void fillSecondStep(String date, String rentalPeriod, String color, String comment) {
        color = color.toLowerCase(); //привел к нижнему регистру для исключения ошибок ввода по регистру
        driver.findElement(dateField).sendKeys(date);
        driver.findElement(dateField).sendKeys(Keys.ENTER); // закрыть календарь

        driver.findElement(rentalPeriodDropdown).click();
        driver.findElement(By.xpath("//div[@class='Dropdown-option' and text()='" + rentalPeriod + "']")).click();

        if (color.contains("жемчуг")) {
            driver.findElement(blackColorCheckbox).click();
        } else if (color.contains("безысходность")) {
            driver.findElement(greyColorCheckbox).click();
        }

        driver.findElement(commentField).sendKeys(comment);
        driver.findElement(orderButton).click();
    }

    public void confirmOrder() {
        driver.findElement(confirmOrderButton).click();
    }

    public boolean isOrderSuccessDisplayed() {
        return driver.findElement(successMessage).isDisplayed();
    }

    public void nextButtonClick() {
        driver.findElement(nextButton).click();
    }

    public WebElement getInputField(String fieldName) {
        WebElement element = null;
        switch (fieldName.toLowerCase()) {
            case "имя":
                element = driver.findElement(nameField);
                break;
            case "фамилия":
                element = driver.findElement(surnameField);
                break;
            case "адрес":
                element = driver.findElement(addressField);
                break;
            case "телефон":
                element = driver.findElement(phoneField);
                break;
        }

        Assert.assertNotNull("Не удалось найти элемент ${fieldName}", element);

        return element;
    }

    public void fillInputFieldText(String fieldName, String value) {
        WebElement element = getInputField(fieldName);
        element.sendKeys(value);
    }

    public String getInputFieldErrorText(String fieldName) {
        return getInputField(fieldName).findElement(errorTextLocator).getText();
    }
}