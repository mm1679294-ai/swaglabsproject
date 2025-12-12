package mypages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Browser {
    public static WebDriver driver;

    public void LaunchBrowser() {
        driver=new FirefoxDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
    }

    public void CloseBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }
}
