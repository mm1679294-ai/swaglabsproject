package mypages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class CartPage {

     WebDriver driver;
      WebDriverWait wait;
    By cartItems = By.className("cart_item");
    By itemPrice = By.className("inventory_item_price");
    By checkoutButton = By.id("checkout");

    public CartPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public List<WebElement> getCartItems() {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(cartItems));
    }

    public double getItemPrice(int index) {
        WebElement priceElement = getCartItems().get(index).findElement(itemPrice);
        wait.until(ExpectedConditions.visibilityOf(priceElement));
        String text = priceElement.getText();
        return Double.parseDouble(text.replace("$", ""));
    }

    public double getCartTotal() {
        double total = 0;
        for (int i = 0; i < getCartItems().size(); i++) {
            total += getItemPrice(i);
        }
        return total;
    }

    public void clickCheckout() {
        driver.findElement(checkoutButton).click();
    }
}
