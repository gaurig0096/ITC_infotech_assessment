package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InventoryPage {

    WebDriver driver;

    By addItem1 = By.id("add-to-cart-sauce-labs-backpack");
    By addItem2 = By.id("add-to-cart-sauce-labs-bike-light");
    By cartIcon = By.className("shopping_cart_link");

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
    }

    public void addProducts() {
        driver.findElement(addItem1).click();
        driver.findElement(addItem2).click();
    }

    public void goToCart() {
        driver.findElement(cartIcon).click();
    }
}