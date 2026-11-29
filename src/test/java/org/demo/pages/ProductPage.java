package org.demo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.demo.config.TestConfig;

import static org.openqa.selenium.support.ui.ExpectedConditions.urlContains;

public class ProductPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By shoppingCarIcon = By.cssSelector("a.shopping_cart_link");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, TestConfig.IMPLICIT_WAIT);
    }

    public void addProductToCart(String productName) {
        String buttonId = "add-to-cart-sauce-labs-" + productName.toLowerCase();
        By specificAddCartButton = By.id(buttonId);
        WebElement addCartButton = driver.findElement(specificAddCartButton);
        wait.until(driver -> addCartButton.isDisplayed());
        addCartButton.click();
    }

    public void clickShoppingCarIcon(){
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, 0);");
        WebElement shoppingCartIconElement = driver.findElement(shoppingCarIcon);
        wait.until(driver -> shoppingCartIconElement.isEnabled());
        shoppingCartIconElement.click();
        wait.until(urlContains("cart.html"));
    }
}
