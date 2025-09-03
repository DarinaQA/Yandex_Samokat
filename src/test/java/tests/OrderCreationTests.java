package tests;

import com.github.javafaker.Faker;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import pageobject.MainPage;
import pageobject.OrderPageAboutRent;
import pageobject.OrderPage;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class OrderCreationTests {

    private WebDriver driver;
    private static final Faker faker = new Faker(new Locale("ru"));

    private static Stream<Arguments> getTestData() {
        return Stream.of(
                // --- Наборы для Chrome ---
                Arguments.of("chrome", "Москва, ул. Лесная, д. 123", "Белорусская", "сутки", "black", "Позвонить за 30 минут"),
                Arguments.of("chrome", "Московская область, г Видное", "Бульвар Дмитрия Донского", "семеро суток", "grey", ""),
                // --- Наборы для Firefox ---
                Arguments.of("firefox", "Москва, ул. Лесная, д. 123", "Белорусская", "сутки", "black", "Позвонить за 30 минут"),
                Arguments.of("firefox", "Московская область, г Видное", "Бульвар Дмитрия Донского", "семеро суток", "grey", "")
        );
    }

    @ParameterizedTest
    @MethodSource("getTestData")
    public void createOrderViaTopButton(String browser, String address, String metro, String period, String color, String comment) {
        runOrderCreationTest(browser, address, metro, period, color, comment, true);
    }

    @ParameterizedTest
    @MethodSource("getTestData")
    public void createOrderViaBottomButton(String browser, String address, String metro, String period, String color, String comment) {
        runOrderCreationTest(browser, address, metro, period, color, comment, false);
    }

    private void runOrderCreationTest(String browser, String address, String metro, String period, String color, String comment, boolean useTopButton) {
        if ("chrome".equalsIgnoreCase(browser)) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
        } else if ("firefox".equalsIgnoreCase(browser)) {
            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver();
        }

        MainPage mainPage = new MainPage(driver);
        OrderPage forWhomPage = new OrderPage(driver);
        OrderPageAboutRent aboutRentPage = new OrderPageAboutRent(driver);

        String firstName = faker.name().firstName();
        String lastName = faker.name().lastName();
        String phoneNumber = "+79" + faker.number().digits(9);
        LocalDate deliveryDate = LocalDate.now().plusDays(7);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
        String formattedDate = deliveryDate.format(formatter);
        System.out.println("Браузер: " + browser + ", Имя: " + firstName + ", Фамилия: " + lastName + ", Телефон: " + phoneNumber);

        mainPage.open();
        mainPage.clickCookieButton();

        if (useTopButton) {
            mainPage.clickTopOrderButton();
        } else {
            mainPage.clickBottomOrderButton();
        }

        forWhomPage.fillForm(firstName, lastName, address, metro, phoneNumber);
        forWhomPage.clickNextButton();

        aboutRentPage.waitForPageLoad();
        aboutRentPage.fillForm(formattedDate, period, color, comment);
        aboutRentPage.clickOrderButton();
        aboutRentPage.clickConfirmButton();

        assertTrue(aboutRentPage.isSuccessModalDisplayed(), "Сообщение об успешном создании заказа не появилось");
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}