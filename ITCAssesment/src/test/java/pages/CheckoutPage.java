package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage {

    WebDriver driver;

    By firstName = By.id("first-name");
    By lastName = By.id("last-name");
    By zip = By.id("postal-code");
    By continueBtn = By.id("continue");
    By finishBtn = By.id("finish");
    By confirmation = By.className("complete-header");

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    public void completeCheckout() {
        driver.findElement(firstName).sendKeys("Gauri");
        driver.findElement(lastName).sendKeys("Test");
        driver.findElement(zip).sendKeys("411001");
        driver.findElement(continueBtn).click();
        driver.findElement(finishBtn).click();
    }

    public String getConfirmation() {
        return driver.findElement(confirmation).getText();
    }
}