package ru.praktikum.scooter;

import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import ru.praktikum.scooter.pageobjects.MainPage;

public class BaseTest {

    protected WebDriver driver;

    @Before
    public void test() {
        /* для тестов в Chrome
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
         */
        FirefoxOptions options = new FirefoxOptions();
        driver = new FirefoxDriver(options);
        driver.get(MainPage.ROOT_URL);
    }

    @After
    public void teardown() {
        driver.quit();
    }
}