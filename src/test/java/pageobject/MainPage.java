package pageobject;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class MainPage {
    private WebDriver driver;
    private static final String URL_PAGE = "https://qa-scooter.praktikum-services.ru/";

    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    public void open() {
        driver.get(URL_PAGE);
    }

    private final String questionLocator = "accordion__heading-%d";
    private final String answerLocator = "accordion__panel-%d";

    public void clickQuestion(int index) {
        WebElement question = driver.findElement(By.id(String.format(questionLocator, index)));
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();", question);
        question.click();
    }

    public String getAnswerText(int index) {
        By by = By.id(String.format(answerLocator, index));
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(by));
        return driver.findElement(by).getText();
    }

    private By cookieButton = By.id("rcc-confirm-button");

    public void clickCookieButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        try {
            WebElement button = wait.until(ExpectedConditions.elementToBeClickable(cookieButton));
            button.click();
        } catch (TimeoutException e) {
            System.out.println("Кнопка 'принять куки' не найдена, продолжается выполнение теста.");
        }
    }

    private By topOrderButton = By.className("Button_Button__ra12g");

    private By bottomOrderButton = By.className("Button_Middle__1CSJM");

    public void clickTopOrderButton() {
        driver.findElement(topOrderButton).click();
    }

    public void clickBottomOrderButton() {
        WebElement element = driver.findElement(bottomOrderButton);
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();", element);
        ((JavascriptExecutor)driver).executeScript("arguments[0].click();", element);
    }
}