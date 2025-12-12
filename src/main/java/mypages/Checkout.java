package mypages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Checkout {
    WebDriver driver;

     By firstNameField = By.id("first-name");
    By lastNameField = By.id("last-name");
     By postalCodeField = By.id("postal-code");
     By continueButton = By.id("continue");
     By finishButton = By.id("finish");
     By itemTotal = By.className("summary_subtotal_label");
     By errorMsg = By.className("error-message-container");

    public Checkout(WebDriver driver) {
        this.driver = driver;
    }

    public void enterFirstName(String firstName) {
        driver.findElement(firstNameField).sendKeys(firstName);
    }

    public void enterLastName(String lastName) {
        driver.findElement(lastNameField).sendKeys(lastName);
    }

    public void enterPostalCode(String postalCode) {
        driver.findElement(postalCodeField).sendKeys(postalCode);
    }

    public void clickContinue() {
        driver.findElement(continueButton).click();
    }

    public void clickFinish() {
        driver.findElement(finishButton).click();
    }

    public String getItemTotalText() {
        return driver.findElement(itemTotal).getText();
    }

    public String getErrorMessage() {
        return driver.findElement(errorMsg).getText();
    }
}