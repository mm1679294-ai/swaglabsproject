package Stepsdeffination;

import io.cucumber.java.en.*;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import mypages.Login;
import mypages.ProductsPage;
import mypages.CartPage;

public class CartSteps {

    WebDriver driver;
    Login login;
    ProductsPage productsPage;
    CartPage cartPage;

    @Given("User is logged in")
    public void user_is_logged_in() {

        driver = new FirefoxDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");

        login = new Login(driver);
        login.EntreData();
        login.LoginButton();

        productsPage = new ProductsPage(driver);
        Assert.assertTrue(productsPage.isOnProductsPage(), "Not on products page after login");
    }

    @When("User adds first product to cart")
    public void user_adds_first_product_to_cart() {
        productsPage.addBackpackToCart();
    }

    @When("User adds second product to cart")
    public void user_adds_second_product_to_cart() {
        productsPage.addBoltTShirtToCart();
    }

    @Then("Cart total should be sum of items")
    public void cart_total_should_be_sum_of_items() {

        productsPage.openCart();
        cartPage = new CartPage(driver);

        int cartSize = cartPage.getCartItems().size();
        Assert.assertEquals(cartSize, 2, "Cart should contain exactly 2 items");

        double sum = cartPage.getItemPrice(0) + cartPage.getItemPrice(1);
        double total = cartPage.getCartTotal();

        Assert.assertEquals(total, sum, 0.01, "Cart total does not match sum of items");

        driver.quit();
    }
}
