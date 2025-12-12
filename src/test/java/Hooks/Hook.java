package Hooks;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import mypages.Browser;

public class Hook {
    Browser browser = new Browser();

    @Before
    public void setup() {
        browser.LaunchBrowser();
    }

    @After
    public void teardown() {
        browser.CloseBrowser();
    }
}
