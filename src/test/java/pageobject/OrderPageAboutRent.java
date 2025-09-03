package pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class OrderPageAboutRent {

    private WebDriver driver;

    private final By aboutRentHeader = By.xpath(".//div[text()='Про аренду']");
    private final By deliveryDateField = By.xpath(".//input[@placeholder='* Когда привезти самокат']");
    private final By rentalPeriodField = By.className("Dropdown-placeholder");
    private final By blackColorCheckbox = By.id("black");
    private final By greyColorCheckbox = By.id("grey");
    private final By commentField = By.xpath(".//input[@placeholder='Комментарий для курьера']");
    private final By orderButton = By.xpath(".//div[@class='Order_Buttons__1xGrp']/button[text()='Заказать']");
    private final By confirmButton = By.xpath(".//button[text()='Да']");
    private final By successModalHeader = By.xpath(".//div[starts-with(text(), 'Заказ оформлен')]");

    private By rentalPeriodOption(String period) {
        return By.xpath(String.format(".//div[@class='Dropdown-menu']/div[text()='%s']", period));
    }

    public OrderPageAboutRent(WebDriver driver) {
        this.driver = driver;
    }

    public void waitForPageLoad() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(aboutRentHeader));
    }

    public void setDeliveryDate(String date) {
        driver.findElement(deliveryDateField).sendKeys(date, Keys.ENTER);
    }

    public void selectRentalPeriod(String period) {
        WebElement rentalField = driver.findElement(rentalPeriodField);
        new WebDriverWait(driver, Duration.ofSeconds(5)).until(ExpectedConditions.elementToBeClickable(rentalField));
        rentalField.click();

        WebElement periodOption = driver.findElement(rentalPeriodOption(period));
        new WebDriverWait(driver, Duration.ofSeconds(5)).until(ExpectedConditions.elementToBeClickable(periodOption));
        periodOption.click();
    }

    public void selectColor(String color) {
        if ("black".equalsIgnoreCase(color)) {
            driver.findElement(blackColorCheckbox).click();
        } else if ("grey".equalsIgnoreCase(color)) {
            driver.findElement(greyColorCheckbox).click();
        }
    }

    public void setComment(String comment) {
        driver.findElement(commentField).sendKeys(comment);
    }

    public void clickOrderButton() {
        WebElement button = driver.findElement(orderButton);
        new WebDriverWait(driver, Duration.ofSeconds(5)).until(ExpectedConditions.elementToBeClickable(button));
        button.click();
    }

    public void clickConfirmButton() {
        WebElement button = driver.findElement(confirmButton);
        new WebDriverWait(driver, Duration.ofSeconds(5)).until(ExpectedConditions.elementToBeClickable(button));
        button.click();
    }

    public void fillForm(String date, String period, String color, String comment) {
        setDeliveryDate(date);
        selectRentalPeriod(period);
        selectColor(color);
        setComment(comment);
    }

    public boolean isSuccessModalDisplayed() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.visibilityOfElementLocated(successModalHeader));
            return driver.findElement(successModalHeader).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}