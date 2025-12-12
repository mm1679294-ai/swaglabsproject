package Stepsdeffination;

import io.cucumber.java.en.*;
import org.testng.Assert;
import org.openqa.selenium.WebDriver;
import mypages.CartPage;
import mypages.Checkout;
import mypages.Complet;
import mypages.*;

public class CheckoutSteps {

    WebDriver driver = Browser.driver;
    Login loginPage;
    ProductsPage productsPage;
    CartPage cartPage;
    Checkout checkoutPage;
    Complet completePage;

    @Given("User has two products in cart and on checkout page")
    public void user_has_two_products_in_cart_and_on_checkout_page() {
        loginPage = new Login(driver);
        loginPage.EntreData();
        loginPage.LoginButton();
        productsPage = new ProductsPage(driver);
        productsPage.addBackpackToCart();
        productsPage.addBoltTShirtToCart();
        productsPage.openCart();
        cartPage = new CartPage(driver);
        cartPage.clickCheckout();
        checkoutPage = new Checkout(driver);
    }

    @When("User fills checkout information")
    public void user_fills_checkout_information() {
        checkoutPage.enterFirstName("ahmed");
        checkoutPage.enterLastName("mohamed");
        checkoutPage.enterPostalCode("11511");
        checkoutPage.clickContinue();
    }

    @Then("Total remains same and finish purchase")
    public void total_remains_same_and_finish_purchase() {
        String totalText = checkoutPage.getItemTotalText();
        Assert.assertTrue(totalText.startsWith("Item total"), "Item total not shown");
        checkoutPage.clickFinish();
        completePage = new Complet(driver);
        Assert.assertEquals(completePage.getCompleteHeader(), "Thank you for your order!");
    }

    @When("User leaves first name empty and continues")
    public void user_leaves_first_name_empty_and_continues() {
        checkoutPage.enterFirstName("");
        checkoutPage.enterLastName("mostfa");
        checkoutPage.enterPostalCode("11511");
        checkoutPage.clickContinue();
    }

    @Then("Checkout error message contains {string}")
    public void checkout_error_message_contains(String expected) {
        String err = checkoutPage.getErrorMessage();
        Assert.assertTrue(err.contains(expected), "Expected checkout error not found. Actual: " + err);
    }
}