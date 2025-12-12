package Stepsdeffination;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import mypages.Browser;
import mypages.Login;
import org.testng.Assert;

public class Loginsteps {

    Login login;

    @Given("user is on login page")
    public void navigatetologinr() {
        login = new Login(Browser.driver);
    }

    @When("user enters valid data")
    public void entarevalidData() {
        login.EntreData();
        login.LoginButton();
    }

    @Then("products page is displayed")
    public void productpage() {
        Assert.assertTrue(login.AssertToproductspage(), "Products page is not displayed!");
    }
}
