package mypages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Login {
    WebDriver driver;

    By username = By.id("user-name");
    By password = By.id("password");
    By loginButton = By.id("login-button");
    By productsTitle = By.className("title");

    public Login(WebDriver driver){
        this.driver = driver;
    }

    public void EntreData(){
        driver.findElement(username).sendKeys("standard_user");
        driver.findElement(password).sendKeys("secret_sauce");
    }

    public void LoginButton(){
        driver.findElement(loginButton).click();
    }

    public boolean AssertToproductspage(){
        return driver.findElement(productsTitle).isDisplayed();
    }
}
