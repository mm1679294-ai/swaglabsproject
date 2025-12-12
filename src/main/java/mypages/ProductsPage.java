package mypages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class ProductsPage {

     WebDriver driver;
     WebDriverWait wait;

    By addBackpack = By.id("add-to-cart-sauce-labs-backpack");
    By addBoltTShirt = By.id("add-to-cart-sauce-labs-bolt-t-shirt");
    By shoppingCart = By.className("shopping_cart_link");
    By productTitle = By.className("title");

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void addBackpackToCart() {
        WebElement backpack = wait.until(ExpectedConditions.elementToBeClickable(addBackpack));
        backpack.click();
    }

    public void addBoltTShirtToCart() {
        WebElement tShirt = wait.until(ExpectedConditions.elementToBeClickable(addBoltTShirt));
        tShirt.click();
    }

    public void openCart() {
        WebElement cart = wait.until(ExpectedConditions.elementToBeClickable(shoppingCart));
        cart.click();
    }

    public boolean isOnProductsPage() {
        WebElement title = wait.until(ExpectedConditions.visibilityOfElementLocated(productTitle));
        return title.getText().equalsIgnoreCase("Products");
    }
}
